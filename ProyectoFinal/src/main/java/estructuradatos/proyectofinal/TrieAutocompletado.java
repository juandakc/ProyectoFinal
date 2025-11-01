package estructuradatos.proyectofinal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrieAutocompletado {
	private static class Node {
		Map<Character, Node> children = new HashMap<>();
		boolean end = false;
	}

	private final Node root = new Node();

	public void insert(String word) {
		Node cur = root;
		for (char ch : word.toLowerCase().toCharArray()) {
			cur = cur.children.computeIfAbsent(ch, k -> new Node());
		}
		cur.end = true;
	}

	public List<String> autocomplete(String prefix) {
		List<String> results = new ArrayList<>();
		Node cur = root;
		for (char ch : prefix.toLowerCase().toCharArray()) {
			cur = cur.children.get(ch);
			if (cur == null) return results;
		}
		dfs(cur, new StringBuilder(prefix.toLowerCase()), results);
		return results;
	}

	private void dfs(Node node, StringBuilder path, List<String> results) {
		if (node.end) results.add(path.toString());
		for (Map.Entry<Character, Node> e : node.children.entrySet()) {
			path.append(e.getKey());
			dfs(e.getValue(), path, results);
			path.deleteCharAt(path.length() - 1);
		}
	}
}
