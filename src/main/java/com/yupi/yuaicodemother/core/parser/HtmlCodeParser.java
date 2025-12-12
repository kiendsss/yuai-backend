package com.yupi.yuaicodemother.core.parser;

import com.yupi.yuaicodemother.ai.model.HtmlCodeResult;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HTML代码解析器
 *
 */
public class HtmlCodeParser implements CodePaser<HtmlCodeResult> {
    private static final Pattern HTML_CODE_PATTERN = Pattern.compile("```html\\s*\\n([\\s\\S]*?)```",Pattern.CASE_INSENSITIVE);

    @Override
    public HtmlCodeResult parseCode(String codeContent){
        HtmlCodeResult result = new HtmlCodeResult();
        // 提取 HTML 代码
        String htmlCode = exctractHtmlCode(codeContent);
        if (htmlCode != null && !htmlCode.trim().isEmpty()){
            result.setHtmlCode(htmlCode.trim());
        }else {
            //如果没有找到代码模块，将整个内容作为HTML
            result.setHtmlCode(codeContent.trim());
        }
        return result;
    }
    /**
     * 提取HTML内容
     * @param content 原始内容
     * @return HTML内容
     */
    private String exctractHtmlCode(String content){
        // 使用正则表达式匹配HTML代码
        Matcher matcher = HTML_CODE_PATTERN.matcher(content);
        if (matcher.find()){
            return matcher.group(1);
        }
        return null;
    }
}
