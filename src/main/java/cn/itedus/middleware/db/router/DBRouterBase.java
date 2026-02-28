package cn.itedus.middleware.db.router;

/**
 * @author: Zhihao Jin
 * @date: 2025-12-4 10:25
 * @description: 数据源基础配置
 */
public class DBRouterBase {

    private String tbIdx;

    public String getTbIdx() {
        return DBContextHolder.getTBKey();
    }

}
