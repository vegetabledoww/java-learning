import java.util.*;

// 题面：见同目录 VersionOrder.md

public class VersionOrder {
    public static List<String>sortVersion(String[] versions){
        Set<String>formalSet = new HashSet<>();//有正式版本的大版本号
        Map<String, Integer>patchCount = new HashMap<>();//大写版本号：补丁版本个数
        for(String v : versions)
        {
            String[] parts = v.split("\\.");
            if(v.startsWith("release.") && parts.length == 2)
            {
                formalSet.add(parts[1]);//添加正式版本
            }
            else if(v.startsWith("patch.") && parts.length==3)
            {
                int oldcount = patchCount.getOrDefault(parts[1], 0);
                patchCount.put(parts[1],oldcount + 1);
                //patchCount.merge(parts[1],1,Integer::sum);
            }
        }
        //只保留有正式版本的大版本号，集合转列表才能进行二元排序
        List<String>majors = new ArrayList<>(formalSet);
        //开始二元排序
        majors.sort((a,b) ->{
            int ca = patchCount.getOrDefault(a, 0);//抓value值
            int cb = patchCount.getOrDefault(b, 0);
            if(ca != cb) return cb - ca;//补丁版本数降序
            return a.compareTo(b);//大版本号升序
        });
        List<String>result = new ArrayList<>();
        for(String m : majors)
        {
            result.add("release." + m);
        }
        return result;
    }
}
