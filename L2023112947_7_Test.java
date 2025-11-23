package lab2;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * L学号_X_Test.java
 *
 * 假设学号为 2023112947，题目编号为 7。
 * 测试类命名为 L2023112947_7_Test.java
 *
 * 测试用例设计总体原则：
 * 1.  **等价类划分：** 根据输入字符串s的特性（长度、字符种类）、pairs列表的特性（空、单对、多对、连接性）进行划分。
 * 2.  **边界值分析：** 字符串最短（1个字符）、pairs最少（0对）、pairs最多（接近s.length^2）、索引边界值（0, s.length-1）。
 * 3.  **特殊情况：** 所有字符相同、所有字符不同、所有字符可交换、部分字符可交换且形成多个连通分量、字符重复等。
 * 4.  **示例验证：** 确保代码能正确处理问题描述中给出的示例。
 */
class L2023112947_7_Test {

    private Solution7 solution = new Solution7();

    /**
     * 辅助方法：将二维数组转换为 List<List<Integer>> 形式的 pairs
     *
     * @param rawPairs 原始的 int[][] 形式的索引对
     * @return 转换后的 List<List<Integer>>
     */
    private List<List<Integer>> createPairs(int[][] rawPairs) {
        List<List<Integer>> pairs = new ArrayList<>();
        for (int[] pair : rawPairs) {
            pairs.add(Arrays.asList(pair[0], pair[1]));
        }
        return pairs;
    }

    @Test
    @DisplayName("测试目的: 验证示例1 - s = \"dcab\", pairs = [[0,3],[1,2]]")
        // 测试用例: s = "dcab", pairs = [[0,3],[1,2]]
        // 预期结果: "bacd"
        // 连通分量: {0,3} (d,b), {1,2} (c,a)
        // 排序后: {0,3} (b,d), {1,2} (a,c)
        // 组合: b a c d
    void testExample1() {
        String s = "dcab";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 3}, {1, 2}});
        assertEquals("bacd", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 验证示例2 - s = \"dcab\", pairs = [[0,3],[1,2],[0,2]]")
        // 测试用例: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
        // 预期结果: "abcd"
        // 连通分量: {0,1,2,3} (d,c,a,b) - 因为0-3, 1-2, 0-2 导致所有索引互通
        // 排序后: {0,1,2,3} (a,b,c,d)
        // 组合: a b c d
    void testExample2() {
        String s = "dcab";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 3}, {1, 2}, {0, 2}});
        assertEquals("abcd", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 验证示例3 - s = \"cba\", pairs = [[0,1],[1,2]]")
        // 测试用例: s = "cba", pairs = [[0,1],[1,2]]
        // 预期结果: "abc"
        // 连通分量: {0,1,2} (c,b,a)
        // 排序后: {0,1,2} (a,b,c)
        // 组合: a b c
    void testExample3() {
        String s = "cba";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 1}, {1, 2}});
        assertEquals("abc", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 边界值 - 空 pairs 列表，字符串应保持不变")
        // 测试用例: s = "abcdef", pairs = []
        // 预期结果: "abcdef"
        // 连通分量: 每个索引都是独立的
        // 排序后: 字符按原样放回
    void testEmptyPairs() {
        String s = "abcdef";
        List<List<Integer>> pairs = new ArrayList<>();
        assertEquals("abcdef", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 边界值 - 单字符字符串")
        // 测试用例: s = "z", pairs = []
        // 预期结果: "z"
        // 连通分量: {0}
        // 排序后: z
    void testSingleCharString() {
        String s = "z";
        List<List<Integer>> pairs = new ArrayList<>();
        assertEquals("z", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 边界值 - 单字符字符串，带退化 pair (0,0)")
        // 测试用例: s = "a", pairs = [[0,0]]
        // 预期结果: "a"
        // 连通分量: {0}
        // 排序后: a
    void testSingleCharStringDegeneratePair() {
        String s = "a";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 0}});
        assertEquals("a", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 所有字符都可交换 (形成一个大的连通分量)")
        // 测试用例: s = "zyxw", pairs = [[0,1],[1,2],[2,3]]
        // 预期结果: "wxyz"
        // 连通分量: {0,1,2,3} (z,y,x,w)
        // 排序后: (w,x,y,z)
        // 组合: w x y z
    void testAllSwappable() {
        String s = "zyxw";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 1}, {1, 2}, {2, 3}});
        assertEquals("wxyz", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 多个不相交的连通分量")
        // 测试用例: s = "gfedcba", pairs = [[0,1],[2,3],[4,5]]
        // 预期结果: "fgdebca"
        // 连通分量: {0,1}(g,f), {2,3}(e,d), {4,5}(c,b), {6}(a)
        // 排序后: {0,1}(f,g), {2,3}(d,e), {4,5}(b,c), {6}(a)
        // 组合: f g d e b c a
    void testDisjointComponents() {
        String s = "gfedcba";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 1}, {2, 3}, {4, 5}});
        assertEquals("fgdebca", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 字符串中包含重复字符，且有交换")
        // 测试用例: s = "banana", pairs = [[0,5],[1,3]]
        // 预期结果: "aananb"
        // 连通分量: {0,5}(b,a), {1,3}(a,a), {2}(n), {4}(n)
        // 排序后: {0,5}(a,b), {1,3}(a,a), {2}(n), {4}(n)
        // 组合:
        // idx 0 -> root(0,5) -> poll 'a'
        // idx 1 -> root(1,3) -> poll 'a'
        // idx 2 -> root(2)   -> poll 'n'
        // idx 3 -> root(1,3) -> poll 'a'
        // idx 4 -> root(4)   -> poll 'n'
        // idx 5 -> root(0,5) -> poll 'b'
        // 结果: a a n a n b
    void testDuplicatesWithSwaps() {
        String s = "banana";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 5}, {1, 3}});
        assertEquals("aananb", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 较长字符串，部分索引可交换")
        // 测试用例: s = "zyxwabcdefg", pairs = [[0,3],[1,2],[4,7]]
        // 预期结果: "wxyza bcdefg"
        // 连通分量:
        // {0,3} (z,w) -> PQ:{w,z}
        // {1,2} (y,x) -> PQ:{x,y}
        // {4,7} (a,d) -> PQ:{a,d}
        // 孤立: {5}(b), {6}(c), {8}(e), {9}(f), {10}(g)
        // 组合:
        // i=0 (root0): 'w'
        // i=1 (root1): 'x'
        // i=2 (root1): 'y'
        // i=3 (root0): 'z'
        // i=4 (root4): 'a'
        // i=5 (孤立): 'b'
        // i=6 (孤立): 'c'
        // i=7 (root4): 'd'
        // i=8 (孤立): 'e'
        // i=9 (孤立): 'f'
        // i=10 (孤立): 'g'
        // 结果: wxyza bcdefg
    void testLongerStringPartialSwaps() {
        String s = "zyxwabcdefg";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 3}, {1, 2}, {4, 7}});
        assertEquals("wxyzabcdefg", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 字符串所有字符相同，无论如何交换结果不变")
        // 测试用例: s = "aaaaa", pairs = [[0,4],[1,3]]
        // 预期结果: "aaaaa"
        // 连通分量: {0,4}(a,a), {1,3}(a,a), {2}(a)
        // 排序后: 仍是 'a'
        // 组合: a a a a a
    void testAllSameChars() {
        String s = "aaaaa";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 4}, {1, 3}});
        assertEquals("aaaaa", solution.smallestStringWithSwaps(s, pairs));
    }

    @Test
    @DisplayName("测试目的: 复杂重叠交换，导致一个大的连通分量")
        // 测试用例: s = "gfedcba", pairs = [[0,1],[1,2],[3,4],[4,5],[2,3]]
        // 预期结果: "bcdefga"
        // 连通分量:
        // {0,1}, {1,2} -> {0,1,2}
        // {3,4}, {4,5} -> {3,4,5}
        // {2,3} 连接 {0,1,2} 和 {3,4,5} -> 最终 {0,1,2,3,4,5}
        // 孤立: {6}(a)
        // 连通分量 {0,1,2,3,4,5} 包含字符: g,f,e,d,c,b。排序后: b,c,d,e,f,g
        // 组合:
        // i=0: 'b'
        // i=1: 'c'
        // i=2: 'd'
        // i=3: 'e'
        // i=4: 'f'
        // i=5: 'g'
        // i=6: 'a'
        // 结果: bcdefga
    void testComplexOverlappingSwaps() {
        String s = "gfedcba";
        List<List<Integer>> pairs = createPairs(new int[][]{{0, 1}, {1, 2}, {3, 4}, {4, 5}, {2, 3}});
        assertEquals("bcdefga", solution.smallestStringWithSwaps(s, pairs));
    }
}
