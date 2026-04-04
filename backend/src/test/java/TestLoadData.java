import com.radiofreq.BackendApplication;
import com.radiofreq.utils.ExcelUtil;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = BackendApplication.class)
@Testable
public class TestLoadData {

    @Resource
    private ExcelUtil excelUtil;

    @Test
    @Transactional
    public void TestLoadDatas() {
        //18版 对应 1L 23版 对应 2L
/*        excelUtil.CSVRegFootNoteLoad("18年划分注脚.csv", 1L);
        excelUtil.CSVRegFootNoteLoad("23年划分注脚.csv", 2L);
        excelUtil.CSVRegAllocLoad("2018无线电频率划分_全地区.csv", 1L);
        excelUtil.CSVRegAllocLoad("2023无线电频率划分_全地区.csv", 2L);*/
    }

}