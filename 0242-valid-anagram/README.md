# [Valid Anagram](https://leetcode.com/problems/valid-anagram/)

**Difficulty**: 🟢 Easy

**Topics**: `Hash Table` `String` `Sorting`

**Approach**: Array

---

## Problem

<p>Given two strings <code>s</code> and <code>t</code>, return <code>true</code> if <code>t</code> is an <span data-keyword="anagram">anagram</span> of <code>s</code>, and <code>false</code> otherwise.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;anagram&quot;, t = &quot;nagaram&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">true</span></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">s = &quot;rat&quot;, t = &quot;car&quot;</span></p>

<p><strong>Output:</strong> <span class="example-io">false</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length, t.length &lt;= 5 * 10<sup>4</sup></code></li>
	<li><code>s</code> and <code>t</code> consist of lowercase English letters.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> What if the inputs contain Unicode characters? How would you adapt your solution to such a case?</p>


---

## Solution

**Language**: Java

**Runtime**: `2 ms` (Beats 99.71%)

**Memory**: `43.9 MB` (Beats 65.49%)

---

## References

**Time Complexity**: O\(n\)

**Space Complexity**: O\(1\)

**Notes**:
Counts characters using a fixed-size 26-element array and then verifies all counts return to zero, achieving linear time with constant extra space.

---

*Solved on: 12/13/2026*

*Auto-synced by [CodeTrail](https://github.com/ThivakarSP/CodeTrail)*