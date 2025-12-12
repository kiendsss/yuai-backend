package com.yupi.yuaicodemother.core.parser;

public interface CodePaser<T> {
    /**
     * 解析代码
     *
     * @param codeContent 原始代码内容
     * @return 解析结果
     */
    T parseCode(String codeContent);
}
