package com.chen.handler;

import com.alibaba.fastjson.JSON;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.session.SqlSessionFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.concurrent.Callable;

public class EsAsyncHandler implements Callable<Boolean> {
    
    ProceedingJoinPoint joinPoint;
    SqlSessionFactory sqlSessionFactory;
    RestHighLevelClient restClient;
    
    public EsAsyncHandler(ProceedingJoinPoint joinPoint, SqlSessionFactory sqlSessionFactory, RestHighLevelClient restClient) {
        this.joinPoint = joinPoint;
        this.sqlSessionFactory = sqlSessionFactory;
        this.restClient = restClient;
    }
    
    @Override
    public Boolean call() throws Exception {
        
        try {
            
            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            String namespace = signature.getDeclaringTypeName() + "." + signature.getName();
            
            Collection<String> names = sqlSessionFactory.getConfiguration().getMappedStatementNames();
            
            if (names.contains(namespace) == false) { //append namespace
                String typeName = signature.getDeclaringTypeName();
                int idx = typeName.lastIndexOf(".");
                String prefix = typeName.substring(0, idx);
                String suffix = typeName.substring(idx, typeName.length());
                namespace = prefix + ".extend" + suffix + "Extend." + signature.getName();
            }
            MappedStatement mappedStatement = sqlSessionFactory.getConfiguration().getMappedStatement(namespace);
            
            SqlCommandType sqlCommandType = mappedStatement.getSqlCommandType();
            
            if (sqlCommandType == SqlCommandType.INSERT) {
                
                Object[] args = joinPoint.getArgs();
                if (args.length > 0) {
                    String indexName = null;
                    Object id = null;
                    Object obj = args[0];
                    
                    if (namespace.contains("ShopMapper")) {
                        indexName = "index_shop";
                        Method method = obj.getClass().getDeclaredMethod("getShop_id", null);
                        id = method.invoke(obj, null);
                    } else if (namespace.contains("GoodsMapper")) {
                        indexName = "index_goods";
                        Method method = obj.getClass().getDeclaredMethod("getGoods_id", null);
                        id = method.invoke(obj, null);
                    }
    
                    if (indexName != null && id != null) {
                        IndexRequest indexRequest = new IndexRequest(indexName);
                        indexRequest.id(id.toString());
                        indexRequest.source(JSON.toJSONString(obj), XContentType.JSON);
                        restClient.index(indexRequest, RequestOptions.DEFAULT);
                    }
                }
            } else if (sqlCommandType == SqlCommandType.UPDATE) {
                Object[] args = joinPoint.getArgs();
                if (args.length > 0) {
                    
                    Object obj = args[0];
                    String indexName = null;
                    Object id = null;
                    
                    if (namespace.contains("ShopMapper")) {
                        indexName = "index_shop";
                        Method method = obj.getClass().getDeclaredMethod("getShop_id", null);
                        id = method.invoke(obj, null);
                    } else if (namespace.contains("GoodsMapper")) {
                        indexName = "index_goods";
                        Method method = obj.getClass().getDeclaredMethod("getGoods_id", null);
                        id = method.invoke(obj, null);
                    }
                    
                    if (indexName != null && id != null) {
                        UpdateRequest updateRequest = new UpdateRequest(indexName, id.toString());
                        String source = JSON.toJSONString(obj);
                        updateRequest.doc(source, XContentType.JSON);
                        restClient.update(updateRequest, RequestOptions.DEFAULT);
                    }
                }
            }else{
                System.err.println("es handler did nothing");
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}
