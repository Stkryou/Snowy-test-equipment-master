package vip.xiaonuo.biz.modular.fangdu.param;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

@Getter
@Setter
public class HistoryDataParam {
    private List<String> categories;
    private List<Series> series;

    @Getter
    @Setter
    public static class Series {
        private String name;
        private List<BigDecimal> data;
    }
}
