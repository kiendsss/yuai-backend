package com.yupi.yuaicodemother.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;
@Description("生成HTML代码文件的结果")
@Data
public class HtmlCodeResult {
    @Description("生成的HTML代码")
    private String htmlCode;
    @Description("生成的HTML代码的描述")
    private String description;
}
