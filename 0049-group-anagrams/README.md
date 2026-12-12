# [Group Anagrams](https://leetcode.com/problems/group-anagrams/)

**Difficulty**: ð¢ Easy

**Topics**: `Array` `Hash Table` `String` `Sorting`

**Approach**: Hash Table

---

## Problem

<p>Given an array of strings <code>strs</code>, group the <span data-keyword="anagram">anagrams</span> together. You can return the answer in <strong>any order</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">strs = [&quot;eat&quot;,&quot;tea&quot;,&quot;tan&quot;,&quot;ate&quot;,&quot;nat&quot;,&quot;bat&quot;]</span></p>

<p><strong>Output:</strong> <span class="example-io">[[&quot;bat&quot;],[&quot;nat&quot;,&quot;tan&quot;],[&quot;ate&quot;,&quot;eat&quot;,&quot;tea&quot;]]</span></p>

<p><strong>Explanation:</strong></p>

<ul>
	<li>There is no string in strs that can be rearranged to form <code>&quot;bat&quot;</code>.</li>
	<li>The strings <code>&quot;nat&quot;</code> and <code>&quot;tan&quot;</code> are anagrams as they can be rearranged to form each other.</li>
	<li>The strings <code>&quot;ate&quot;</code>, <code>&quot;eat&quot;</code>, and <code>&quot;tea&quot;</code> are anagrams as they can be rearranged to form each other.</li>
</ul>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">strs = [&quot;&quot;]</span></p>

<p><strong>Output:</strong> <span class="example-io">[[&quot;&quot;]]</span></p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">strs = [&quot;a&quot;]</span></p>

<p><strong>Output:</strong> <span class="example-io">[[&quot;a&quot;]]</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= strs.length &lt;= 10<sup>4</sup></code></li>
	<li><code>0 &lt;= strs[i].length &lt;= 100</code></li>
	<li><code>strs[i]</code> consists of lowercase English letters.</li>
</ul>


---

## Solution

**Language**: Java

**Runtime**: `7 ms` (Beats 86.30%)

**Memory**: `49.1 MB` (Beats 63.95%)

---

## References

**Time Complexity**: O\(N*K*logK\)

**Space Complexity**: O\(N*K\)

**Notes**:
Sort each string to create a canonical key and store strings in a hash map keyed by that sorted form, grouping all anagrams together.

---

*Solved on: 12/12/2026*

---

## Version 2

**Language**: Java

**Runtime**: `21 ms` (11.65%)

**Memory**: `49.4 MB` (33.65%)

*Solved on: 12/12/2026*

### References (v2)

**Approach**: Hash Table

**Time Complexity**: O\(N*K\)

**Space Complexity**: O\(N*K\)

**Notes**:
Counts characters to build a frequency signature for each string and stores strings in a hash map keyed by that signature; runs in linear time over all characters and uses linear extra space for the map and keys.


*Auto-synced by [CodeTrail](https://github.com/ThivakarSP/CodeTrail)*