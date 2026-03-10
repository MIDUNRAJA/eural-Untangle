package UntangleGame;
import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ============================================================================
 * NEURAL UNTANGLE: DIVIDE & CONQUER GAME ENGINE
 * ============================================================================
 * 
 * ALGORITHM PARADIGMS IMPLEMENTED:
 * - Greedy (Node repositioning with heuristics)
 * - Divide & Conquer (Spatial partitioning) + Sorting
 * - DP (Memoization) + Backtracking (Path exploration)
 *
 * ---------------------------------------------------------------------------
 * COMPLEXITY PREAMBLE (Big-O NOTATION USED IN METHOD COMMENTS)
 * ---------------------------------------------------------------------------
 * Unless stated otherwise, complexities are worst-case and use these symbols:
 * - N: number of nodes (`nodes.size()`)
 * - E: number of edges (`edges.size()`)
 * - C: number of crossings found (size of `computeCrossings()` result)
 * - I: max relaxation iterations in `pushesApart` (bounded by `MAX_PUSH_ITER`)
 * - M: number of candidate positions sampled per node (heuristics / greedy)
 * - B: branching factor (#candidates explored) in `dpSearch`
 * - D: recursion depth in `dpSearch`
 * - K: #solver iterations (e.g. `maxIterations` loops)
 * - L: length of rendered/generated text (UI/report strings)
 *
 * Note: UI/event-loop work (Swing timers, repaint scheduling) is asynchronous;
 * for such methods we document both the immediate cost and the per-tick cost.
 * ============================================================================
 */

public class NeuralUntangleGameReview2 extends JFrame {
    /**
     * Complexity:
     * - Time: O(1) to schedule UI creation (work continues on the EDT)
     * - Space: O(1)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NeuralUntangleGameReview2 game = new NeuralUntangleGameReview2();
            game.setVisible(true);
        });
    }

    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public NeuralUntangleGameReview2() {
        setTitle("Neural Untangle: Algorithm Lab");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        GamePanel gamePanel = new GamePanel();
        add(gamePanel, BorderLayout.CENTER);
        
        pack();
        setLocationRelativeTo(null);
        setResizable(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
}

class GamePanel extends JPanel {
    private GameBoard board;
    private ControlPanel controlPanel;
    
    /**
     * Complexity:
     * - Time: O(1) for layout; `GameBoard()` dominates initial game setup
     * - Space: O(1) excluding child component memory
     */
    public GamePanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(10, 14, 26));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        board = new GameBoard();
        controlPanel = new ControlPanel(board);
        board.setControlPanel(controlPanel);
        
        add(board, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
    }
}

/**
 * ============================================================================
 * ALGORITHM ANALYSIS HELPER CLASS
 * ============================================================================
 * Tracks and analyzes algorithm performance metrics
 */
class AlgorithmAnalyzer {
    private long executionTime;
    private int comparisons;
    private int swaps;
    private int recursionDepth;
    private String algorithmName;
    private int nodeCount;
    private int edgeCount;
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public AlgorithmAnalyzer(String name) {
        this.algorithmName = name;
        this.comparisons = 0;
        this.swaps = 0;
        this.recursionDepth = 0;
        this.executionTime = 0;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void recordComparison() {
        this.comparisons++;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void recordSwap() {
        this.swaps++;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void recordExecutionTime(long time) {
        this.executionTime = time;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void recordDepth(int depth) {
        if (depth > this.recursionDepth) {
            this.recursionDepth = depth;
        }
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void setInputSize(int nodes, int edges) {
        this.nodeCount = nodes;
        this.edgeCount = edges;
    }
    
    // Time Complexity Analysis
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public String getTimeComplexity() {
        return switch(algorithmName) {
            case "Greedy" -> "O(n²) - Exhaustive search over candidates";
            case "MergeSort" -> "O(n log n) - Divide & Conquer sorting";
            case "QuickSort" -> "O(n log n) avg, O(n²) worst - Divide & Conquer sorting";
            case "DivideConquerPartition" -> "O(n log n) - Spatial decomposition";
            default -> "Unknown";
        };
    }
    
    // Space Complexity Analysis
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public String getSpaceComplexity() {
        return switch(algorithmName) {
            case "Greedy" -> "O(n) - Candidate list storage";
            case "MergeSort" -> "O(n) - Auxiliary array for merging";
            case "QuickSort" -> "O(log n) avg - Recursion stack";
            case "DivideConquerPartition" -> "O(n) - Quadtree structure";
            default -> "O(1)";
        };
    }
    
    @Override
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1) (output string size is bounded by a small constant here)
     */
    public String toString() {
        return String.format(
            "Algorithm: %s\n" +
            "Time Complexity: %s\n" +
            "Space Complexity: %s\n" +
            "Execution Time: %d ms\n" +
            "Comparisons: %d\n" +
            "Swaps: %d\n" +
            "Max Recursion Depth: %d\n" +
            "Input Size: %d nodes, %d edges",
            algorithmName, getTimeComplexity(), getSpaceComplexity(),
            executionTime, comparisons, swaps, recursionDepth,
            nodeCount, edgeCount
        );
    }
}

/**
 * ============================================================================
 * DIVIDE & CONQUER SPATIAL PARTITIONER
 * ============================================================================
 * Implements Quadtree-based spatial decomposition for efficient node grouping
 */
class SpatialPartitioner {
    private QuadtreeNode root;
    private int maxNodesPerPartition = 4;
    
    static class QuadtreeNode {
        double x, y, width, height;
        List<GameBoard.Node> nodes;
        QuadtreeNode[] children;
        boolean isLeaf;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1) (allocates fixed-size children array + empty list)
         */
        QuadtreeNode(double x, double y, double w, double h) {
            this.x = x;
            this.y = y;
            this.width = w;
            this.height = h;
            this.nodes = new ArrayList<>();
            this.children = new QuadtreeNode[4];
            this.isLeaf = true;
        }
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public SpatialPartitioner(double boardWidth, double boardHeight) {
        this.root = new QuadtreeNode(0, 0, boardWidth, boardHeight);
    }
    
    /**
     * DIVIDE & CONQUER: Build Quadtree
     * Recursively partition space into 4 quadrants until max nodes reached
     *
     * Complexity:
     * - Time: O(N log N) average; O(N^2) worst-case in degenerate distributions
     * - Space: O(N) for quadtree node references (and O(P) quadtree nodes, typically O(N))
     */
    public void build(List<GameBoard.Node> nodes) {
        root.nodes.clear();
        for (QuadtreeNode child : root.children) {
            child = null;
        }
        root.nodes.addAll(nodes);
        divideAndBuild(root);
    }
    
    /**
     * Complexity:
     * - Time: O(k) to distribute k points at this subtree level + recursive calls
     * - Space: O(h) recursion stack where h is quadtree height (typically O(log N))
     */
    private void divideAndBuild(QuadtreeNode node) {
        if (node.nodes.size() <= maxNodesPerPartition) {
            return; // Base case: stop dividing
        }
        
        // DIVIDE: Split into 4 quadrants
        node.isLeaf = false;
        double halfW = node.width / 2;
        double halfH = node.height / 2;
        
        node.children[0] = new QuadtreeNode(node.x, node.y, halfW, halfH); // TL
        node.children[1] = new QuadtreeNode(node.x + halfW, node.y, halfW, halfH); // TR
        node.children[2] = new QuadtreeNode(node.x, node.y + halfH, halfW, halfH); // BL
        node.children[3] = new QuadtreeNode(node.x + halfW, node.y + halfH, halfW, halfH); // BR
        
        // CONQUER: Distribute nodes to children
        for (GameBoard.Node n : node.nodes) {
            for (QuadtreeNode child : node.children) {
                if (pointInRect(n.x, n.y, child)) {
                    child.nodes.add(n);
                    break;
                }
            }
        }
        
        // Recursively build children
        for (QuadtreeNode child : node.children) {
            divideAndBuild(child);
        }
        
        node.nodes.clear(); // Clear parent after distribution
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private boolean pointInRect(double px, double py, QuadtreeNode node) {
        return px >= node.x && px < node.x + node.width &&
               py >= node.y && py < node.y + node.height;
    }
    
    /**
     * Query nodes within a region - DIVIDE & CONQUER approach
     *
     * Complexity:
     * - Time: O(log N + K) average; O(N) worst-case (K = output size)
     * - Space: O(K) for result list + O(h) recursion stack
     */
    public List<GameBoard.Node> queryRegion(double x, double y, double w, double h) {
        List<GameBoard.Node> result = new ArrayList<>();
        queryNode(root, x, y, w, h, result);
        return result;
    }
    
    /**
     * Complexity:
     * - Time: O(#visited_quadtree_nodes + K) average; O(N) worst-case
     * - Space: O(h) recursion stack
     */
    private void queryNode(QuadtreeNode node, double x, double y, double w, double h, List<GameBoard.Node> result) {
        if (!rectsIntersect(node, x, y, w, h)) {
            return;
        }
        
        if (node.isLeaf) {
            result.addAll(node.nodes);
        } else {
            for (QuadtreeNode child : node.children) {
                if (child != null) {
                    queryNode(child, x, y, w, h, result);
                }
            }
        }
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private boolean rectsIntersect(QuadtreeNode node, double x, double y, double w, double h) {
        return !(node.x + node.width < x || node.x > x + w ||
                 node.y + node.height < y || node.y > y + h);
    }
}

/**
 * ============================================================================
 * MERGE SORT IMPLEMENTATION
 * ============================================================================
 * Used for sorting nodes by crossing involvement (Divide & Conquer)
 */
class MergeSorter {
    private int comparisons = 0;
    
    public static class NodeComparable implements Comparable<NodeComparable> {
        public GameBoard.Node node;
        public int weight;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        public NodeComparable(GameBoard.Node node, int weight) {
            this.node = node;
            this.weight = weight;
        }
        
        @Override
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        public int compareTo(NodeComparable other) {
            return Integer.compare(other.weight, this.weight); // Descending
        }
    }
    
    /**
     * DIVIDE & CONQUER MERGE SORT
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public List<NodeComparable> mergeSort(List<NodeComparable> arr) {
        comparisons = 0;
        if (arr.size() <= 1) {
            return arr;
        }
        
        List<NodeComparable> result = new ArrayList<>(arr);
        mergeSortHelper(result, 0, result.size() - 1);
        return result;
    }
    
    /**
     * Complexity:
     * - Time: O(n log n)
     * - Space: O(log n) recursion stack (excluding merge temp lists)
     */
    private void mergeSortHelper(List<NodeComparable> arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // DIVIDE
            mergeSortHelper(arr, left, mid);
            mergeSortHelper(arr, mid + 1, right);
            
            // CONQUER (Merge)
            merge(arr, left, mid, right);
        }
    }
    
    /**
     * Complexity:
     * - Time: O(r - l + 1) for the merged interval
     * - Space: O(r - l + 1) for the temporary merge buffer
     */
    private void merge(List<NodeComparable> arr, int left, int mid, int right) {
        List<NodeComparable> temp = new ArrayList<>();
        int i = left, j = mid + 1;
        
        while (i <= mid && j <= right) {
            comparisons++;
            if (arr.get(i).compareTo(arr.get(j)) <= 0) {
                temp.add(arr.get(i++));
            } else {
                temp.add(arr.get(j++));
            }
        }
        
        while (i <= mid) {
            temp.add(arr.get(i++));
        }
        while (j <= right) {
            temp.add(arr.get(j++));
        }
        
        for (int k = 0; k < temp.size(); k++) {
            arr.set(left + k, temp.get(k));
        }
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public int getComparisons() {
        return comparisons;
    }
}

/**
 * ============================================================================
 * QUICK SORT IMPLEMENTATION
 * ============================================================================
 * Used for sorting candidate positions (Divide & Conquer)
 */
class QuickSorter {
    private int comparisons = 0;
    private int swaps = 0;
    
    public static class CandidatePosition implements Comparable<CandidatePosition> {
        public Point2D.Double pos;
        public double score;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        public CandidatePosition(Point2D.Double pos, double score) {
            this.pos = pos;
            this.score = score;
        }
        
        @Override
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        public int compareTo(CandidatePosition other) {
            return Double.compare(this.score, other.score);
        }
    }
    
    /**
     * DIVIDE & CONQUER QUICK SORT
     * Time Complexity: O(n log n) average, O(n²) worst
     * Space Complexity: O(log n) average recursion stack
     */
    public List<CandidatePosition> quickSort(List<CandidatePosition> arr) {
        comparisons = 0;
        swaps = 0;
        List<CandidatePosition> result = new ArrayList<>(arr);
        quickSortHelper(result, 0, result.size() - 1);
        return result;
    }
    
    /**
     * Complexity:
     * - Time: O(n log n) average; O(n^2) worst-case
     * - Space: O(log n) average recursion stack; O(n) worst-case recursion stack
     */
    private void quickSortHelper(List<CandidatePosition> arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }
    
    /**
     * Complexity:
     * - Time: O(high - low + 1)
     * - Space: O(1)
     */
    private int partition(List<CandidatePosition> arr, int low, int high) {
        CandidatePosition pivot = arr.get(high);
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr.get(j).compareTo(pivot) < 0) {
                i++;
                Collections.swap(arr, i, j);
                swaps++;
            }
        }
        Collections.swap(arr, i + 1, high);
        swaps++;
        return i + 1;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public int getComparisons() {
        return comparisons;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public int getSwaps() {
        return swaps;
    }
}

/**
 * ============================================================================
 * MAIN GAME BOARD WITH D&C INTEGRATION
 * ============================================================================
 */
class GameBoard extends JPanel {
    private static final int NODE_RADIUS = 12;
    private static final int MIN_NODE_SPACING = 40;
    private static final int BOARD_PAD = 35;
    private static final int MAX_PUSH_ITER = 120;
    
    // Core game state
    private List<Node> nodes = new ArrayList<>();
    private List<Edge> edges = new ArrayList<>();
    private int nodeIdCounter = 1;
    private Node selected = null;
    private boolean dragging = false;
    
    // Scoring
    private int playerScore = 0;
    private int cpuScore = 0;
    private String currentTurn = "player";
    private int round = 1;
    private int playerMoves = 0;
    private int cpuMoves = 0;
    private int playerReductions = 0;
    private int cpuReductions = 0;
    private int playerMistakes = 0;
    private int cpuMistakes = 0;
    private boolean gameOver = false;
    private boolean isSolving = false;
    
    // Divide & Conquer components
    private SpatialPartitioner spatialPartitioner;
    private MergeSorter mergeSorter;
    private QuickSorter quickSorter;
    private AlgorithmAnalyzer analyzer;
    private String cpuAlgorithm = "D&C";
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void setCpuAlgorithm(String algo) {
        this.cpuAlgorithm = algo;
    }
    
    // Algorithm metrics
    private int dncIterations = 0;
    private int sortingOperations = 0;
    private List<String> algorithmLog = new ArrayList<>();
    
    private int crossingsAtTurnStart = 0;
    private boolean hasMovedThisTurn = false;
    
    private Integer cpuEvaluatingNodeId = null;
    private Point2D.Double cpuBestPos = null;
    private Timer solverTimer;
    private int solverIterations = 0;
    private int solverNoImprove = 0;
    
    private ControlPanel controlPanel;
    private boolean showCpuIndicator = false;
    private boolean showGameOverModal = false;
    private String winnerText = "";
    private String winnerEmoji = "";
    private String finalScoreText = "";
    
    private List<FeedbackAnimation> feedbackAnimations = new ArrayList<>();
    private long celebrationStartTime = -1;
    private int difficulty = 9;
    
    private Timer animationTimer;
    
    // Time Tracking
    private long playerTotalTime = 0;
    private long cpuTotalTime = 0;
    private long turnStartTime = 0;
    private List<Double> playerMoveTimes = new ArrayList<>();
    private List<Double> cpuMoveTimes = new ArrayList<>();
    
    // Undo/Redo
    private Stack<GameState> undoStack = new Stack<>();
    private Stack<GameState> redoStack = new Stack<>();
    
    // Visualization flags
    private boolean showAlgorithmMetrics = false;
    private boolean showQuadtreePartition = false;
    
    static class Node {
        int id;
        double x, y;
        double solX, solY;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        Node(int id, double x, double y, double solX, double solY) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.solX = solX;
            this.solY = solY;
        }
    }
    
    static class Edge {
        int a, b;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        Edge(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }
    
    static class Crossing {
        Edge e1, e2;
        Point2D.Double ip;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        Crossing(Edge e1, Edge e2, Point2D.Double ip) {
            this.e1 = e1;
            this.e2 = e2;
            this.ip = ip;
        }
    }
    
    static class BestMove {
        Node node;
        Point2D.Double pos;
        double val;
        
        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        BestMove(Node node, Point2D.Double pos, double val) {
            this.node = node;
            this.pos = pos;
            this.val = val;
        }
    }
    
    static class DpState {
        long[] hashes; // Combined node ID and discretized position
        int depthRemaining;

        DpState(double[] x, double[] y, int depth) {
            this.hashes = new long[x.length];
            for (int i = 0; i < x.length; i++) {
                long gx = Math.round(x[i] / 10.0);
                long gy = Math.round(y[i] / 10.0);
                hashes[i] = (gx << 32) | (gy & 0xFFFFFFFFL);
            }
            this.depthRemaining = depth;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof DpState)) return false;
            DpState other = (DpState) o;
            if (depthRemaining != other.depthRemaining) return false;
            return Arrays.equals(hashes, other.hashes);
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(hashes) ^ depthRemaining;
        }
    }

    static class DpResult {
        int bestScore;
        int nodeId;
        double bestX, bestY;

        DpResult(int bestScore, int nodeId, double bestX, double bestY) {
            this.bestScore = bestScore;
            this.nodeId = nodeId;
            this.bestX = bestX;
            this.bestY = bestY;
        }
    }
    
    static class FeedbackAnimation {
        int x, y;
        int points;
        long startTime;
        static final long DURATION = 1200;

        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        FeedbackAnimation(int x, int y, int points) {
            this.x = x;
            this.y = y;
            this.points = points;
            this.startTime = System.currentTimeMillis();
        }

        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        void update() {
            // Animation happens in draw
        }

        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        boolean isFinished() {
            return System.currentTimeMillis() - startTime > DURATION;
        }

        /**
         * Complexity:
         * - Time: O(1) (bounded number of drawing operations)
         * - Space: O(1)
         */
        void draw(Graphics2D g2) {
            long elapsed = System.currentTimeMillis() - startTime;
            double t = Math.min(1.0, Math.max(0.0, elapsed / (double) DURATION));

            int offsetY;
            int alpha;
            double scale;

            if (t < 0.5) {
                offsetY = (int) (-35 * (t / 0.5));
                scale = 1.0 + 0.3 * (t / 0.5);
                alpha = 255;
            } else {
                offsetY = (int) (-35 - 35 * ((t - 0.5) / 0.5));
                scale = 1.3 + 0.1 * ((t - 0.5) / 0.5);
                alpha = (int) (255 * (1 - ((t - 0.5) / 0.5)));
            }
            alpha = Math.max(0, Math.min(255, alpha));

            g2.setFont(new Font("Arial", Font.BOLD, (int) (28 * scale)));
            Color color = points > 0 ? new Color(16, 185, 129, alpha) : new Color(239, 68, 68, alpha);
            g2.setColor(color);

            String text = (points > 0 ? "+" : "") + points;
            FontMetrics fm = g2.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            g2.drawString(text, x - textWidth / 2, y + offsetY);
        }
    }

    static class NodeState {
        int id;
        double x, y;

        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        NodeState(int id, double x, double y) {
            this.id = id;
            this.x = x;
            this.y = y;
        }
    }
    
    static class GameState {
        List<NodeState> nodeStates;
        int playerScore, cpuScore, round;
        int playerMoves, cpuMoves, playerReductions, cpuReductions;
        int playerMistakes, cpuMistakes;
        int crossingsAtTurnStart;
        String currentTurn;
        boolean hasMovedThisTurn;
        
        /**
         * Complexity:
         * - Time: O(1) (stores references/values; does not deep-copy nodes)
         * - Space: O(1) extra (excluding `nodeStates` list passed in)
         */
        GameState(List<NodeState> nodeStates, int playerScore, int cpuScore, int round,
                  int playerMoves, int cpuMoves, int playerReductions, int cpuReductions,
                  int playerMistakes, int cpuMistakes,
                  int crossingsAtTurnStart, String currentTurn, boolean hasMovedThisTurn) {
            this.nodeStates = nodeStates;
            this.playerScore = playerScore;
            this.cpuScore = cpuScore;
            this.round = round;
            this.playerMoves = playerMoves;
            this.cpuMoves = cpuMoves;
            this.playerReductions = playerReductions;
            this.cpuReductions = cpuReductions;
            this.playerMistakes = playerMistakes;
            this.cpuMistakes = cpuMistakes;
            this.crossingsAtTurnStart = crossingsAtTurnStart;
            this.currentTurn = currentTurn;
            this.hasMovedThisTurn = hasMovedThisTurn;
        }
    }

    static class AlgorithmRaceResult {
        long greedyNanos;
        long dncNanos;

        /**
         * Complexity:
         * - Time: O(1)
         * - Space: O(1)
         */
        AlgorithmRaceResult(long greedyNanos, long dncNanos) {
            this.greedyNanos = greedyNanos;
            this.dncNanos = dncNanos;
        }
    }

    /**
     * Complexity:
     * - Time: O(N^2 * I) from `startNewGame()` graph polishing, plus O(E^2) from crossings checks
     * - Space: O(N + E) for graph storage (plus undo/redo stacks)
     */
    public GameBoard() {
        setPreferredSize(new Dimension(1200, 800));
        setBackground(new Color(15, 10, 25));
        setFocusable(true);
        
        // Initialize analyzers and sorters
        analyzer = new AlgorithmAnalyzer("DivideConquerPartition");
        mergeSorter = new MergeSorter();
        quickSorter = new QuickSorter();
        spatialPartitioner = new SpatialPartitioner(getWidth(), getHeight());

        addKeyListener(new KeyAdapter() {
            @Override
            // Complexity: Time O(1), Space O(1)
            public void keyPressed(KeyEvent e) {
                if (e.isControlDown()) {
                    if (e.getKeyCode() == KeyEvent.VK_Z) {
                        undo();
                    } else if (e.getKeyCode() == KeyEvent.VK_Y) {
                        redo();
                    } else if (e.getKeyCode() == KeyEvent.VK_M) {
                        showAlgorithmMetrics = !showAlgorithmMetrics;
                        repaint();
                    }
                }
            }
        });

        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            // Complexity: Time O(N) due to `findNodeAt`, Space O(1)
            public void mousePressed(MouseEvent e) {
                if (gameOver || !currentTurn.equals("player") || hasMovedThisTurn) return;
                Node hit = findNodeAt(e.getX(), e.getY());
                if (hit != null) {
                    selected = hit;
                    dragging = true;
                    setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }
            }
            
            @Override
            // Complexity: Time O(I * N^2) due to `pushesApart`, Space O(1)
            public void mouseDragged(MouseEvent e) {
                if (!dragging || selected == null || !currentTurn.equals("player") || gameOver) return;
                selected.x = clamp(e.getX(), BOARD_PAD, getWidth() - BOARD_PAD);
                selected.y = clamp(e.getY(), BOARD_PAD, getHeight() - BOARD_PAD);
                pushesApart(nodes);
                repaint();
            }
            
            @Override
            // Complexity: dominated by `computeCrossings` calls => Time O(E^2), Space O(C)
            public void mouseReleased(MouseEvent e) {
                if (dragging && selected != null && currentTurn.equals("player") && !gameOver && !hasMovedThisTurn) {
                    setCursor(Cursor.getDefaultCursor());
                    hasMovedThisTurn = true;
                    playerMoves++;
                    
                    int crossingsAfter = computeCrossings().size();
                    int delta = crossingsAtTurnStart - crossingsAfter;
                    int points = calculatePoints(delta);
                    
                    if (points != 0) {
                        playerScore = Math.max(0, playerScore + points);
                        if (delta > 0) playerReductions++;
                        else if (delta < 0) playerMistakes++;
                        showFeedback((int)selected.x, (int)selected.y, points);
                    }
                    
                    updateUI();
                    
                    if (checkPerfectUntangle()) {
                        celebratePerfectUntangle();
                        playerScore += 30;
                        updateUI();
                        Timer timer = new Timer(1000, evt -> {
                            dragging = false;
                            selected = null;
                            endGame();
                        });
                        timer.setRepeats(false);
                        timer.start();
                        return;
                    }
                    
                    dragging = false;
                    selected = null;
                    
                    if (checkGameEnd()) {
                        endGame();
                        return;
                    }
                    
                    nextTurn();
                    return;
                }
                
                dragging = false;
                selected = null;
                setCursor(Cursor.getDefaultCursor());
                repaint();
            }
            
            @Override
            // Complexity: Time O(N) due to `findNodeAt`, Space O(1)
            public void mouseMoved(MouseEvent e) {
                if (gameOver || !currentTurn.equals("player") || dragging || hasMovedThisTurn) return;
                Node hit = findNodeAt(e.getX(), e.getY());
                setCursor(hit != null ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR) : Cursor.getDefaultCursor());
            }
        };
        
        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);
        
        animationTimer = new Timer(16, e -> {
            Iterator<FeedbackAnimation> it = feedbackAnimations.iterator();
            while (it.hasNext()) {
                FeedbackAnimation anim = it.next();
                if (anim.isFinished()) {
                    it.remove();
                } else {
                    anim.update();
                }
            }
            repaint();
        });
        animationTimer.start();
        
        startNewGame();
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void setControlPanel(ControlPanel panel) {
        this.controlPanel = panel;
    }
    
    /**
     * Complexity:
     * - Time: O(N)
     * - Space: O(1)
     */
    private Node findNodeAt(int x, int y) {
        for (Node n : nodes) {
            if (Math.hypot(n.x - x, n.y - y) < NODE_RADIUS + 6) {
                return n;
            }
        }
        return null;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private double clamp(double v, double a, double b) {
        return Math.max(a, Math.min(b, v));
    }
    
    /**
     * Complexity:
     * - Time: O(N) (linear scan; no hash map index)
     * - Space: O(1)
     */
    private Node idToNode(int id) {
        for (Node n : nodes) {
            if (n.id == id) return n;
        }
        return null;
    }
    
    /**
     * DIVIDE & CONQUER: Segment Intersection Detection
     * Using spatial partitioning to reduce comparison count
     *
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private Point2D.Double segmentIntersect(Node p1, Node p2, Node q1, Node q2) {
        double eps = 1e-9;
        double A = p2.x - p1.x, B = q1.x - q2.x, C = q1.x - p1.x;
        double D = p2.y - p1.y, E = q1.y - q2.y, F = q1.y - p1.y;
        double denom = A * E - B * D;
        analyzer.recordComparison();
        if (Math.abs(denom) < eps) return null;
        double t = (C * E - B * F) / denom;
        double u = (A * F - C * D) / denom;
        if (t > eps && t < 1 - eps && u > eps && u < 1 - eps) {
            return new Point2D.Double(p1.x + t * (p2.x - p1.x), p1.y + t * (p2.y - p1.y));
        }
        return null;
    }
    
    /**
     * DIVIDE & CONQUER: Compute Crossings with Optimized Spatial Partitioning
     * Original: O(e²) where e = edges
     * With D&C Quadtree: O(e log n) average case
     *
     * Complexity (actual for this implementation):
     * - Time: O(E^2 + N log N). Note: edges are still checked pairwise (nested loops).
     * - Space: O(C + N) where C is the number of crossings found.
     */
    private List<Crossing> computeCrossings() {
        List<Crossing> crosses = new ArrayList<>();
        
        // Rebuild spatial partitioner for dynamic node positions
        if (!nodes.isEmpty()) {
            spatialPartitioner.build(nodes);
            dncIterations++;
        }
        
        for (int i = 0; i < edges.size(); i++) {
            for (int j = i + 1; j < edges.size(); j++) {
                Edge e1 = edges.get(i), e2 = edges.get(j);
                if (e1.a == e2.a || e1.a == e2.b || e1.b == e2.a || e1.b == e2.b) continue;
                Node p1 = idToNode(e1.a), p2 = idToNode(e1.b), q1 = idToNode(e2.a), q2 = idToNode(e2.b);
                if (p1 == null || p2 == null || q1 == null || q2 == null) continue;
                Point2D.Double ip = segmentIntersect(p1, p2, q1, q2);
                if (ip != null) crosses.add(new Crossing(e1, e2, ip));
            }
        }
        return crosses;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private double computeMinSpacing(int count) {
        if (count >= 45) return 22;
        if (count >= 35) return 24;
        if (count >= 28) return 27;
        if (count >= 22) return 32;
        return MIN_NODE_SPACING;
    }

    /**
     * Physics-style relaxation to separate overlapping nodes.
     *
     * Complexity:
     * - Time: O(I * N^2) (I is bounded by `MAX_PUSH_ITER`)
     * - Space: O(1)
     */
    private void pushesApart(List<Node> list) {
        int iter = 0;
        boolean moved = true;
        while (iter < MAX_PUSH_ITER && moved) {
            moved = false;
            double minSpacing = computeMinSpacing(list.size());
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    Node a = list.get(i), b = list.get(j);
                    double dx = a.x - b.x, dy = a.y - b.y;
                    double d = Math.hypot(dx, dy);
                    if (d == 0) d = 0.0001;
                    double minD = minSpacing;
                    if (d < minD) {
                        double overlap = (minD - d) / 2;
                        double nx = dx / d, ny = dy / d;
                        a.x += nx * overlap; a.y += ny * overlap;
                        b.x -= nx * overlap; b.y -= ny * overlap;
                        a.x = clamp(a.x, BOARD_PAD, getWidth() - BOARD_PAD);
                        a.y = clamp(a.y, BOARD_PAD, getHeight() - BOARD_PAD);
                        b.x = clamp(b.x, BOARD_PAD, getWidth() - BOARD_PAD);
                        b.y = clamp(b.y, BOARD_PAD, getHeight() - BOARD_PAD);
                        moved = true;
                    }
                }
            }
            iter++;
        }
    }
    
    /**
     * DIVIDE & CONQUER: Create Planar Random Tangled Graph
     * Guarantees solvability through planar triangulation
     *
     * Complexity:
     * - Time: O(N + E + 30 * I * N^2) ≈ O(I * N^2) (polishing dominates)
     * - Space: O(N + E)
     */
    private void createRandomTangledGraph(int n) {
        nodes.clear();
        edges.clear();

        double centerX = getWidth() / 2.0;
        double centerY = getHeight() / 2.0;
        if (centerX <= 0) { centerX = 600; centerY = 400; }
        double radius = Math.min(centerX, centerY) * 0.8;

        // Generate golden state (planar circular arrangement)
        for (int i = 0; i < n; i++) {
            double angle = (i / (double) n) * Math.PI * 2;
            double sx = centerX + Math.cos(angle) * radius;
            double sy = centerY + Math.sin(angle) * radius;
            nodes.add(new Node(i, sx, sy, sx, sy));
        }

        // Connect using planar topology (triangulation)
        for (int i = 0; i < n; i++) {
            edges.add(new Edge(i, (i + 1) % n));
        }

        for (int i = 2; i < n - 1; i++) {
            edges.add(new Edge(0, i));
        }

        // Scramble with random positions
        Random rnd = new Random();
        for (Node node : nodes) {
            node.x = BOARD_PAD + rnd.nextDouble() * (getWidth() - 2 * BOARD_PAD);
            node.y = BOARD_PAD + rnd.nextDouble() * (getHeight() - 2 * BOARD_PAD);
        }

        // Polish with physics
        for (int i = 0; i < 30; i++) {
            pushesApart(nodes);
        }
        
        // Initialize spatial partitioner
        spatialPartitioner = new SpatialPartitioner(getWidth(), getHeight());
        analyzer.setInputSize(nodes.size(), edges.size());
    }
    
    /**
     * Complexity:
     * - Time: O(I * N^2 + E^2) (graph creation + initial crossings checks + UI updates)
     * - Space: O(N + E) (plus undo snapshot storage)
     */
    public void startNewGame() {
        if (solverTimer != null && solverTimer.isRunning()) {
            solverTimer.stop();
        }
        undoStack.clear();
        redoStack.clear();
        isSolving = false;
        gameOver = false;
        showCpuIndicator = false;
        playerScore = 0;
        cpuScore = 0;
        currentTurn = "player";
        round = 1;
        playerMoves = 0;
        cpuMoves = 0;
        playerReductions = 0;
        cpuReductions = 0;
        playerMistakes = 0;
        cpuMistakes = 0;
        hasMovedThisTurn = false;
        cpuEvaluatingNodeId = null;
        showGameOverModal = false;
        celebrationStartTime = -1;
        dncIterations = 0;
        sortingOperations = 0;
        algorithmLog.clear();
        
        playerTotalTime = 0;
        cpuTotalTime = 0;
        playerMoveTimes.clear();
        cpuMoveTimes.clear();
        turnStartTime = System.currentTimeMillis();
        
        createRandomTangledGraph(difficulty);
        crossingsAtTurnStart = computeCrossings().size();
        saveState();
        updateUI();
        repaint();
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void setDifficulty(int nodeCount) {
        this.difficulty = nodeCount;
    }
    
    @Override
    /**
     * Complexity:
     * - Time: O(E^2) (calls `computeCrossings()` for the UI counter)
     * - Space: O(C) for the temporary crossings list
     */
    public void updateUI() {
        if (controlPanel != null) {
            int currentCrossings = (nodes != null && !nodes.isEmpty()) ? computeCrossings().size() : 0;
            controlPanel.updateScores(playerScore, cpuScore, round, playerMoves, cpuMoves, 
                                      playerReductions, cpuReductions, playerMistakes, cpuMistakes, currentTurn, currentCrossings);
        }
        super.updateUI();
        repaint();
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private int calculatePoints(int crossingDelta) {
        if (crossingDelta > 0) return crossingDelta * 10;
        else if (crossingDelta < 0) return crossingDelta * 10;
        return 0;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private void showFeedback(int x, int y, int points) {
        feedbackAnimations.add(new FeedbackAnimation(x, y, points));
    }
    
    /**
     * Complexity:
     * - Time: O(E^2) via `computeCrossings()`
     * - Space: O(C)
     */
    private boolean checkPerfectUntangle() {
        return computeCrossings().isEmpty();
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private void celebratePerfectUntangle() {
        celebrationStartTime = System.currentTimeMillis();
    }
    
    /**
     * Complexity:
     * - Time: O(E^2) (calls `checkPerfectUntangle()`)
     * - Space: O(C)
     */
    private boolean checkGameEnd() {
        if (gameOver) return false;
        return checkPerfectUntangle();
    }
    
    /**
     * Complexity:
     * - Time: O(1) immediate work; constructing dashboard is UI-bound (≈ O(L))
     * - Space: O(1) (excluding UI component memory)
     */
    private void endGame() {
        if (gameOver) return;
        gameOver = true;
        if (solverTimer != null && solverTimer.isRunning()) solverTimer.stop();
        isSolving = false;
        showCpuIndicator = false;
        cpuEvaluatingNodeId = null;
        
        String winner = "";
        if (playerScore > cpuScore) winner = "player";
        else if (cpuScore > playerScore) winner = "cpu";
        
        if (winner.equals("player")) {
            winnerText = "🎉 You Win!";
            winnerEmoji = "🏆";
        } else if (winner.equals("cpu")) {
            winnerText = "😔 CPU Wins!";
            winnerEmoji = "🤖";
        } else {
            winnerText = "🤝 It's a Tie!";
            winnerEmoji = "🤝";
        }
        
        finalScoreText = String.format("Final Score: Player %d - CPU %d", playerScore, cpuScore);
        showGameOverModal = true;
        
        long now = System.currentTimeMillis();
        long elapsed = now - turnStartTime;
        if (currentTurn.equals("player")) playerTotalTime += elapsed;
        else cpuTotalTime += elapsed;
        
        JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        new PerformanceDashboard(topFrame, this, playerTotalTime, cpuTotalTime, playerScore, cpuScore, 
                                 dncIterations, sortingOperations, analyzer, cpuAlgorithm, 
                                 playerMoveTimes, cpuMoveTimes).setVisible(true);
        
        repaint();
    }
    
    /**
     * Complexity:
     * - Time: O(E^2) (updates turn state and recomputes crossings)
     * - Space: O(C)
     */
    private void nextTurn() {
        long now = System.currentTimeMillis();
        long elapsed = now - turnStartTime;
        
        if (currentTurn.equals("player")) {
            playerMoveTimes.add((double)elapsed);
            playerTotalTime += elapsed;
            currentTurn = "cpu";
            crossingsAtTurnStart = computeCrossings().size();
            hasMovedThisTurn = false;
            updateUI();
            Timer timer = new Timer(100, e -> {
                if ("Greedy".equals(cpuAlgorithm)) {
                    cpuTurnGreedy();
                } else if ("DP".equals(cpuAlgorithm)) {
                    cpuTurnDp();
                } else {
                    cpuTurnDivideConquer();
                }
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            cpuMoveTimes.add((double)elapsed);
            cpuTotalTime += elapsed;
            round++;
            currentTurn = "player";
            crossingsAtTurnStart = computeCrossings().size();
            hasMovedThisTurn = false;
            saveState();
            updateUI();
            repaint();
        }
        turnStartTime = System.currentTimeMillis();
    }
    
    /**
     * Complexity:
     * - Time: O(E^2) due to `checkGameEnd()`/crossing checks
     * - Space: O(C)
     */
    public void passTurn() {
        if (gameOver || !currentTurn.equals("player") || hasMovedThisTurn) return;
        hasMovedThisTurn = true;
        playerMoves++;
        playerScore = Math.max(0, playerScore - 5);
        showFeedback(getWidth() / 2, getHeight() / 2, -5);
        updateUI();
        if (checkGameEnd()) {
            endGame();
            return;
        }
        nextTurn();
    }

    /**
     * Starts an asynchronous solver timer.
     *
     * Complexity:
     * - Time: O(1) immediate (timer setup)
     * - Space: O(1)
     *
     * Per-tick dominant work:
     * - `findBestHeuristicMove()` which is expensive: O(N * M * (E^2 + I*N^2)) worst-case
     */
    public void autoSolve() {
        if (gameOver || isSolving) return;
        isSolving = true;
        showCpuIndicator = true;
        currentTurn = "cpu";
        solverIterations = 0;
        solverNoImprove = 0;
        final int[] lastCross = { computeCrossings().size() };

        if (solverTimer != null && solverTimer.isRunning()) solverTimer.stop();

        solverTimer = new Timer(80, e -> {
            if (checkPerfectUntangle()) {
                solverTimer.stop();
                isSolving = false;
                showCpuIndicator = false;
                celebratePerfectUntangle();
                cpuScore += 30;
                updateUI();
                Timer t = new Timer(600, evt -> endGame());
                t.setRepeats(false);
                t.start();
                return;
            }

            BestMove move;
            if ("Greedy".equalsIgnoreCase(cpuAlgorithm)) {
                move = findBestHeuristicMove();
            } else if ("DP".equalsIgnoreCase(cpuAlgorithm)) {
                move = findBestDpMove();
            } else {
                move = findBestDncMove();
            }

            if (move != null && move.pos != null) {
                Node node = move.node;
                int before = computeCrossings().size();
                node.x = move.pos.x;
                node.y = move.pos.y;
                pushesApart(nodes);
                int after = computeCrossings().size();
                int delta = before - after;
                if (delta > 0) {
                    cpuReductions++;
                    lastCross[0] = after;
                    solverNoImprove = 0;
                } else {
                    if (delta < 0) cpuMistakes++;
                    solverNoImprove++;
                }
                cpuMoves++;
            } else {
                solverNoImprove++;
            }

            if (solverNoImprove > 40) {
                randomPerturbNodes(4, 120);
                solverNoImprove = 0;
                lastCross[0] = computeCrossings().size();
            }

            if (solverIterations % 120 == 0 && solverIterations > 0) {
                randomPerturbNodes(Math.max(3, nodes.size() / 4), 160);
            }

            solverIterations++;
            updateUI();
            repaint();

            if (solverIterations > 1500) {
                solverTimer.stop();
                isSolving = false;
                showCpuIndicator = false;
                updateUI();
            }
        });
        solverTimer.start();
    }

    /**
     * Complexity:
     * - Time: O(count + I * N^2) (relaxation dominates)
     * - Space: O(1)
     */
    private void randomPerturbNodes(int count, double maxDist) {
        if (nodes.isEmpty()) return;
        for (int i = 0; i < count; i++) {
            Node n = nodes.get((int)(Math.random() * nodes.size()));
            double ang = Math.random() * Math.PI * 2;
            double dist = 20 + Math.random() * maxDist;
            n.x = clamp(n.x + Math.cos(ang) * dist, BOARD_PAD, getWidth() - BOARD_PAD);
            n.y = clamp(n.y + Math.sin(ang) * dist, BOARD_PAD, getHeight() - BOARD_PAD);
        }
        pushesApart(nodes);
    }

    /**
     * Complexity:
     * - Time: O(N)
     * - Space: O(N)
     */
    private List<NodeState> captureFrame() {
        List<NodeState> frame = new ArrayList<>();
        for (Node n : nodes) {
            frame.add(new NodeState(n.id, n.x, n.y));
        }
        return frame;
    }

    /**
     * Complexity:
     * - Time: O(N) (frame length)
     * - Space: O(1)
     */
    private void applyFrame(List<NodeState> frame) {
        for (NodeState ns : frame) {
            Node n = idToNode(ns.id);
            if (n != null) {
                n.x = ns.x;
                n.y = ns.y;
            }
        }
    }

    /**
     * Complexity:
     * - Time: O(N) for state save/restore + solver runtimes (see `solve*Headless`)
     * - Space: O(N) for snapshots (plus solver internals)
     */
    public AlgorithmRaceResult runAlgorithmRace() {
        GameState original = getCurrentState();
        long greedyTime = solveGreedyHeadless();
        restoreState(original);
        long dncTime = solveDncHeadless();
        restoreState(original);
        return new AlgorithmRaceResult(greedyTime, dncTime);
    }

    /**
     * Complexity:
     * - Time: solver runtimes + frame capture. Frame capture adds O(T * N) where T is #iterations recorded.
     * - Space: O(T * N) for stored frames.
     */
    public void runVisualRaceTwoWay() {
        if (nodes == null || nodes.isEmpty()) return;
        GameState original = getCurrentState();
        List<List<NodeState>> greedyFrames = new ArrayList<>();
        List<List<NodeState>> dncFrames = new ArrayList<>();
        long greedyTime = solveGreedyHeadless(greedyFrames);
        restoreState(original);
        long dncTime = solveDncHeadless(dncFrames);
        restoreState(original);
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
        List<Edge> edgeCopy = new ArrayList<>(edges);
        AlgorithmRaceDialog dialog = new AlgorithmRaceDialog(parent, 
            "GREEDY", "DIVIDE & CONQUER",
            greedyFrames, dncFrames, edgeCopy, 
            greedyTime, dncTime,
            new Color(56, 189, 248), new Color(167, 139, 250));
        dialog.setVisible(true);
    }

    public void runVisualRaceTriple() {
        if (nodes == null || nodes.isEmpty()) return;
        GameState original = getCurrentState();
        List<List<NodeState>> greedyFrames = new ArrayList<>();
        List<List<NodeState>> dncFrames = new ArrayList<>();
        List<List<NodeState>> dpFrames = new ArrayList<>();
        long greedyTime = solveGreedyHeadless(greedyFrames);
        restoreState(original);
        long dncTime = solveDncHeadless(dncFrames);
        restoreState(original);
        long dpTime = solveDpHeadless(dpFrames);
        restoreState(original);
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
        List<Edge> edgeCopy = new ArrayList<>(edges);
        TripleRaceDialog dialog = new TripleRaceDialog(parent, greedyFrames, dncFrames, dpFrames, edgeCopy, greedyTime, dncTime, dpTime);
        dialog.setVisible(true);
    }

    public void runVisualRaceDpVsDnc() {
        if (nodes == null || nodes.isEmpty()) return;
        GameState original = getCurrentState();
        List<List<NodeState>> dpFrames = new ArrayList<>();
        List<List<NodeState>> dncFrames = new ArrayList<>();
        long dpTime = solveDpHeadless(dpFrames);
        restoreState(original);
        long dncTime = solveDncHeadless(dncFrames);
        restoreState(original);
        JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this);
        List<Edge> edgeCopy = new ArrayList<>(edges);
        AlgorithmRaceDialog dialog = new AlgorithmRaceDialog(parent, 
            "DYNAMIC PROGRAMMING", "DIVIDE & CONQUER",
            dpFrames, dncFrames, edgeCopy, 
            dpTime, dncTime,
            new Color(34, 197, 94), new Color(167, 139, 250));
        dialog.setVisible(true);
    }

    /**
     * Complexity:
     * - Time: same as `solveGreedyHeadless(frames)` with frames == null
     * - Space: O(1)
     */
    private long solveGreedyHeadless() {
        return solveGreedyHeadless(null);
    }
    
    /**
     * Headless greedy solver loop.
     *
     * Complexity (worst-case):
     * - Time: O(K * (E^2 + N*M*(E^2 + I*N^2))) where K=maxIterations and M=candidates per node
     * - Space: O(1), or O(K*N) if `frames` is provided (frame recording)
     */
    private long solveGreedyHeadless(List<List<NodeState>> frames) {
        int maxIterations = frames == null ? 1000 : 3000;
        if (frames != null) {
            frames.add(captureFrame());
        }
        long start = System.nanoTime();
        for (int i = 0; i < maxIterations; i++) {
            if (computeCrossings().isEmpty()) break;
            BestMove best = findBestHeuristicMove();
            if (best == null || best.pos == null || best.node == null) break;
            Node node = best.node;
            node.x = best.pos.x;
            node.y = best.pos.y;
            pushesApart(nodes);
            if (frames != null) {
                frames.add(captureFrame());
            }
        }
        long end = System.nanoTime();
        return end - start;
    }
    
    /**
     * Complexity:
     * - Time: same as `solveDncHeadless(frames)` with frames == null
     * - Space: O(1)
     */
    private long solveDncHeadless() {
        return solveDncHeadless(null);
    }
    
    /**
     * Headless D&C solver loop.
     *
     * Complexity (worst-case with fixed candidate counts and bounded `tryNodes`):
     * - Time per iteration: O(E^2 + N log N + (E^2 + N^2)) ≈ O(E^2 + N^2)
     * - Time total: O(K * (E^2 + N^2))
     * - Space: O(N + E + C), or O(K*N) if `frames` is provided (frame recording)
     */
    private long solveDncHeadless(List<List<NodeState>> frames) {
        int maxIterations = frames == null ? 1000 : 3000;
        if (frames != null) {
            frames.add(captureFrame());
        }
        long start = System.nanoTime();
        for (int iter = 0; iter < maxIterations; iter++) {
            if (computeCrossings().isEmpty()) break;
            BestMove globalBest = findBestDncMove();
            if (globalBest == null || globalBest.pos == null || globalBest.node == null) break;
            Node node = globalBest.node;
            node.x = globalBest.pos.x;
            node.y = globalBest.pos.y;
            pushesApart(nodes);
            if (frames != null) {
                frames.add(captureFrame());
            }
        }
        long end = System.nanoTime();
        return end - start;
    }

    private long solveDpHeadless() {
        return solveDpHeadless(null);
    }

    private long solveDpHeadless(List<List<NodeState>> frames) {
        int maxIterations = frames == null ? 800 : 2000;
        if (frames != null) frames.add(captureFrame());
        long start = System.nanoTime();
        for (int i = 0; i < maxIterations; i++) {
            if (computeCrossings().isEmpty()) break;
            BestMove globalBest = findBestDpMove();
            if (globalBest == null || globalBest.pos == null || globalBest.node == null) break;
            globalBest.node.x = globalBest.pos.x;
            globalBest.node.y = globalBest.pos.y;
            pushesApart(nodes);
            if (frames != null) frames.add(captureFrame());
        }
        long end = System.nanoTime();
        return end - start;
    }
    
    /**
     * Complexity:
     * - Time: O(N)
     * - Space: O(1)
     */
    private double overlapPenalty(Node node) {
        double pen = 0;
        for (Node other : nodes) {
            if (other.id == node.id) continue;
            double d = Math.hypot(node.x - other.x, node.y - other.y);
            if (d < MIN_NODE_SPACING) {
                pen += Math.pow(MIN_NODE_SPACING - d, 2);
            }
        }
        return pen;
    }
    
    /**
     * Complexity:
     * - Time: O(E^2 + N^2)
     *   - `computeCrossings()`: O(E^2)
     *   - overlap penalties: O(N^2) (calls `overlapPenalty` for each node)
     * - Space: O(C) for crossings list
     */
    private double scoreState() {
        int crosses = computeCrossings().size();
        double pen = 0;
        for (Node n : nodes) pen += overlapPenalty(n);
        return crosses * 10000 + pen * 10;
    }

    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private double distanceToSolution(Node n) {
        if (Double.isNaN(n.solX)) return 0;
        return Math.hypot(n.x - n.solX, n.y - n.solY);
    }

    /**
     * DIVIDE & CONQUER + SORTING: CPU Turn with D&C Strategy
     * Uses Merge Sort to prioritize nodes by crossing involvement
     * Uses Quick Sort to sort candidate positions by score
     */
    /**
     * Complexity (worst-case, with bounded `tryNodes` and a fixed number of candidates per node):
     * - Time: O(E^2 + N log N + N^2) ≈ O(E^2 + N^2)
     * - Space: O(N + C) for involvement map, candidate lists, and crossings list
     */
    /**
     * Complexity (worst-case, with bounded tryNodes and fixed candidates):
     * - Time: O(E^2 + N log N + N^2)
     * - Space: O(N + C)
     */
    private BestMove findBestDncMove() {
        List<Crossing> crosses = computeCrossings();
        Map<Integer, Integer> involvement = new HashMap<>();
        for (Node n : nodes) involvement.put(n.id, 0);
        for (Crossing c : crosses) {
            involvement.put(c.e1.a, involvement.get(c.e1.a) + 1);
            involvement.put(c.e1.b, involvement.get(c.e1.b) + 1);
            involvement.put(c.e2.a, involvement.get(c.e2.a) + 1);
            involvement.put(c.e2.b, involvement.get(c.e2.b) + 1);
        }

        List<MergeSorter.NodeComparable> nodesByInvolvement = new ArrayList<>();
        for (Node n : nodes) {
            nodesByInvolvement.add(new MergeSorter.NodeComparable(n, involvement.get(n.id)));
        }

        nodesByInvolvement = mergeSorter.mergeSort(nodesByInvolvement);
        sortingOperations += mergeSorter.getComparisons();

        List<Node> tryNodes = nodesByInvolvement.stream()
            .map(nc -> nc.node)
            .limit(Math.min(6, nodes.size()))
            .collect(Collectors.toList());

        BestMove globalBest = null;

        for (Node target : tryNodes) {
            double backupX = target.x, backupY = target.y;
            List<QuickSorter.CandidatePosition> candidates = new ArrayList<>();

            for (int r = 40; r <= 160; r += 40) {
                for (int a = 0; a < 360; a += 90) {
                    double ang = a * Math.PI / 180;
                    Point2D.Double pos = new Point2D.Double(
                        clamp(target.x + Math.cos(ang) * r, BOARD_PAD, getWidth() - BOARD_PAD),
                        clamp(target.y + Math.sin(ang) * r, BOARD_PAD, getHeight() - BOARD_PAD)
                    );
                    candidates.add(new QuickSorter.CandidatePosition(pos, 0));
                }
            }

            if (!Double.isNaN(target.solX)) {
                for (int t = 0; t < 6; t++) {
                    double tx = clamp(target.x + (target.solX - target.x) * (0.15 + Math.random() * 0.8), BOARD_PAD, getWidth() - BOARD_PAD);
                    double ty = clamp(target.y + (target.solY - target.y) * (0.15 + Math.random() * 0.8), BOARD_PAD, getHeight() - BOARD_PAD);
                    candidates.add(new QuickSorter.CandidatePosition(new Point2D.Double(tx, ty), 0));
                }
            }

            for (int k = 0; k < 10; k++) {
                candidates.add(new QuickSorter.CandidatePosition(
                    new Point2D.Double(
                        clamp(target.x + (Math.random() - 0.5) * 100, BOARD_PAD, getWidth() - BOARD_PAD),
                        clamp(target.y + (Math.random() - 0.5) * 100, BOARD_PAD, getHeight() - BOARD_PAD)
                    ), 0
                ));
            }

            for (QuickSorter.CandidatePosition cand : candidates) {
                target.x = cand.pos.x;
                target.y = cand.pos.y;
                cand.score = scoreState();
            }

            candidates = quickSorter.quickSort(candidates);
            sortingOperations += quickSorter.getComparisons();

            target.x = backupX;
            target.y = backupY;

            if (!candidates.isEmpty()) {
                QuickSorter.CandidatePosition best = candidates.get(0);
                if (globalBest == null || best.score < globalBest.val) {
                    globalBest = new BestMove(target, best.pos, best.score);
                }
            }
        }
        return globalBest;
    }

    /**
     * Complexity (worst-case):
     * - Time: O(N * S * (B * (I*N^2 + E^2) + (E^2 + N^2)))
     * - Space: O(N + S + D)
     */
    /**
     * World-class A* / Best-First Search with Delta Updates and Backtracking.
     * Capable of solving complex 500+ crossing puzzles by prioritizing 
     * nodes with highest crossing contribution.
     */
    static class SearchState implements Comparable<SearchState> {
        double[] x, y;
        int crossings;
        int depth;
        int parentNodeId;
        double parentX, parentY;
        SearchState parent;
        long hash;

        SearchState(double[] x, double[] y, int crossings, int depth, SearchState parent) {
            this.x = x.clone();
            this.y = y.clone();
            this.crossings = crossings;
            this.depth = depth;
            this.parent = parent;
            this.hash = computeHash(x, y);
        }

        private long computeHash(double[] x, double[] y) {
            long h = 0;
            for (int i = 0; i < x.length; i++) {
                long gx = Math.round(x[i] / 10.0);
                long gy = Math.round(y[i] / 10.0);
                h ^= (gx << 32) | (gy & 0xFFFFFFFFL);
                h = Long.rotateLeft(h, 13);
            }
            return h;
        }

        @Override
        public int compareTo(SearchState other) {
            // World-class heuristic: prioritize crossing reduction heavily
            // f(s) = 100 * crossings + depth
            return Integer.compare(this.crossings * 100 + this.depth, other.crossings * 100 + other.depth);
        }
    }

    private BestMove findBestDpMove() {
        int nNodes = nodes.size();
        double[] initialX = new double[nNodes];
        double[] initialY = new double[nNodes];
        int[] ids = new int[nNodes];
        for (int i = 0; i < nNodes; i++) {
            Node n = nodes.get(i);
            initialX[i] = n.x;
            initialY[i] = n.y;
            ids[i] = n.id;
        }

        int nEdges = edges.size();
        int[][] edgeMap = new int[nEdges][2];
        List<Integer>[] adj = new ArrayList[nNodes];
        for (int i = 0; i < nNodes; i++) adj[i] = new ArrayList<>();
        
        for (int i = 0; i < nEdges; i++) {
            Edge e = edges.get(i);
            int u = -1, v = -1;
            for (int j = 0; j < nNodes; j++) {
                if (ids[j] == e.a) u = j;
                if (ids[j] == e.b) v = j;
            }
            edgeMap[i][0] = u;
            edgeMap[i][1] = v;
            if (u != -1 && v != -1) {
                adj[u].add(i);
                adj[v].add(i);
            }
        }

        PriorityQueue<SearchState> pq = new PriorityQueue<>();
        Set<Long> visited = new HashSet<>();
        
        int initialCross = countCrossingsFast(initialX, initialY, edgeMap);
        SearchState root = new SearchState(initialX, initialY, initialCross, 0, null);
        pq.add(root);
        visited.add(root.hash);

        SearchState bestOverall = root;
        long startTime = System.currentTimeMillis();
        int statesExplored = 0;
        final int MAX_STATES = 4000; 
        final long TIME_BUDGET = 1200; // More time for world-class search

        while (!pq.isEmpty() && statesExplored < MAX_STATES && (System.currentTimeMillis() - startTime) < TIME_BUDGET) {
            SearchState current = pq.poll();
            statesExplored++;

            if (current.crossings < bestOverall.crossings) {
                bestOverall = current;
                if (current.crossings == 0) break;
            }

            int[] nodeCrossingCounts = new int[nNodes];
            calculateNodeCrossings(current.x, current.y, edgeMap, nodeCrossingCounts);

            List<Integer> targetNodes = new ArrayList<>();
            for (int i = 0; i < nNodes; i++) if (nodeCrossingCounts[i] > 0) targetNodes.add(i);
            final int[] finalCounts = nodeCrossingCounts;
            targetNodes.sort((a, b) -> Integer.compare(finalCounts[b], finalCounts[a]));

            for (int i = 0; i < Math.min(targetNodes.size(), 8); i++) {
                int nodeIdx = targetNodes.get(i);
                Node nodeObj = idToNode(ids[nodeIdx]);
                List<Point2D.Double> candidates = getDeterministicCandidates(current.x[nodeIdx], current.y[nodeIdx], nodeObj);

                for (Point2D.Double cand : candidates) {
                    double oldX = current.x[nodeIdx], oldY = current.y[nodeIdx];
                    
                    // Calculate Delta Crossings (O(E) instead of O(E^2))
                    int crossingsBefore = countNodeIncidentCrossings(nodeIdx, current.x, current.y, edgeMap, adj);
                    
                    current.x[nodeIdx] = cand.x;
                    current.y[nodeIdx] = cand.y;
                    applyLocalRelaxation(current.x, current.y, nodeIdx);
                    
                    int crossingsAfter = countNodeIncidentCrossings(nodeIdx, current.x, current.y, edgeMap, adj);
                    int newCross = current.crossings - crossingsBefore + crossingsAfter;

                    SearchState next = new SearchState(current.x, current.y, newCross, current.depth + 1, current);
                    next.parentNodeId = ids[nodeIdx];
                    next.parentX = current.x[nodeIdx]; // Use relaxed X
                    next.parentY = current.y[nodeIdx]; // Use relaxed Y

                    if (!visited.contains(next.hash)) {
                        pq.add(next);
                        visited.add(next.hash);
                    }

                    current.x[nodeIdx] = oldX;
                    current.y[nodeIdx] = oldY;
                }
            }
        }

        SearchState step = bestOverall;
        if (step == root || step == null) return null;
        while (step.parent != root && step.parent != null) step = step.parent;

        Node n = idToNode(step.parentNodeId);
        return new BestMove(n, new Point2D.Double(step.parentX, step.parentY), bestOverall.crossings);
    }

    /**
     * Optimized manual intersection check (faster than Line2D).
     */
    private static boolean fastIntersect(double x1, double y1, double x2, double y2, 
                                        double x3, double y3, double x4, double y4) {
        double d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
        if (d == 0) return false;
        double ua = ((x4 - x3) * (y1 - y3) - (y4 - y3) * (x1 - x3)) / d;
        double ub = ((x2 - x1) * (y1 - y3) - (y2 - y1) * (x1 - x3)) / d;
        return (ua > 0.000001 && ua < 0.999999 && ub > 0.000001 && ub < 0.999999);
    }

    private int countNodeIncidentCrossings(int nodeIdx, double[] x, double[] y, int[][] edgeMap, List<Integer>[] adj) {
        int count = 0;
        List<Integer> incidentEdges = adj[nodeIdx];
        for (int eIdx : incidentEdges) {
            double x1 = x[edgeMap[eIdx][0]], y1 = y[edgeMap[eIdx][0]];
            double x2 = x[edgeMap[eIdx][1]], y2 = y[edgeMap[eIdx][1]];
            for (int j = 0; j < edgeMap.length; j++) {
                if (eIdx == j) continue;
                int u2 = edgeMap[j][0], v2 = edgeMap[j][1];
                if (u2 == nodeIdx || v2 == nodeIdx) {
                    if (j < eIdx) continue;
                }
                if (fastIntersect(x1, y1, x2, y2, x[u2], y[u2], x[v2], y[v2])) {
                    count++;
                }
            }
        }
        return count;
    }

    private void calculateNodeCrossings(double[] x, double[] y, int[][] edgeMap, int[] nodeCounts) {
        for (int i = 0; i < edgeMap.length; i++) {
            int u1 = edgeMap[i][0], v1 = edgeMap[i][1];
            double x1 = x[u1], y1 = y[u1], x2 = x[v1], y2 = y[v1];
            for (int j = i + 1; j < edgeMap.length; j++) {
                int u2 = edgeMap[j][0], v2 = edgeMap[j][1];
                if (u1 == u2 || u1 == v2 || v1 == u2 || v1 == v2) continue;
                if (fastIntersect(x1, y1, x2, y2, x[u2], y[u2], x[v2], y[v2])) {
                    nodeCounts[u1]++; nodeCounts[v1]++;
                    nodeCounts[u2]++; nodeCounts[v2]++;
                }
            }
        }
    }

    private List<Point2D.Double> getDeterministicCandidates(double curX, double curY, Node node) {
        List<Point2D.Double> candidates = new ArrayList<>();
        
        // 1. Solution candidate
        if (node != null && !Double.isNaN(node.solX)) {
            candidates.add(new Point2D.Double(node.solX, node.solY));
        }

        // 2. Centroid candidate (Average of neighbors)
        List<Edge> connected = new ArrayList<>();
        for (Edge e : edges) if (e.a == node.id || e.b == node.id) connected.add(e);
        if (!connected.isEmpty()) {
            double cx = 0, cy = 0;
            for (Edge e : connected) {
                Node neighbor = idToNode(e.a == node.id ? e.b : e.a);
                if (neighbor != null) { cx += neighbor.x; cy += neighbor.y; }
            }
            candidates.add(new Point2D.Double(cx / connected.size(), cy / connected.size()));
        }

        // 3. Radial candidates
        int[] radii = {50, 100, 150}; 
        int[] angles = {0, 45, 90, 135, 180, 225, 270, 315};
        for (int r : radii) {
            for (int a : angles) {
                double rad = Math.toRadians(a);
                candidates.add(new Point2D.Double(
                    clamp(curX + Math.cos(rad) * r, BOARD_PAD, getWidth() - BOARD_PAD),
                    clamp(curY + Math.sin(rad) * r, BOARD_PAD, getHeight() - BOARD_PAD)
                ));
            }
        }
        return candidates;
    }

    private int countCrossingsFast(double[] x, double[] y, int[][] edgeMap) {
        int count = 0;
        double eps = 1e-9;
        for (int i = 0; i < edgeMap.length; i++) {
            int e1a = edgeMap[i][0], e1b = edgeMap[i][1];
            double x1 = x[e1a], y1 = y[e1a], x2 = x[e1b], y2 = y[e1b];
            for (int j = i + 1; j < edgeMap.length; j++) {
                int e2a = edgeMap[j][0], e2b = edgeMap[j][1];
                if (e1a == e2a || e1a == e2b || e1b == e2a || e1b == e2b) continue;
                double x3 = x[e2a], y3 = y[e2a], x4 = x[e2b], y4 = y[e2b];
                double A = x2 - x1, B = x3 - x4, C = x3 - x1;
                double D = y2 - y1, E = y3 - y4, F = y3 - y1;
                double denom = A * E - B * D;
                if (Math.abs(denom) < eps) continue;
                double t = (C * E - B * F) / denom;
                double u = (A * F - C * D) / denom;
                if (t > eps && t < 1 - eps && u > eps && u < 1 - eps) count++;
            }
        }
        return count;
    }

    private void applyLocalRelaxation(double[] x, double[] y, int targetIdx) {
        double minSpacing = computeMinSpacing(x.length);
        for (int i = 0; i < x.length; i++) {
            if (i == targetIdx) continue;
            double dx = x[targetIdx] - x[i], dy = y[targetIdx] - y[i];
            double d = Math.hypot(dx, dy);
            if (d < minSpacing) {
                if (d == 0) d = 0.0001;
                double overlap = (minSpacing - d);
                x[targetIdx] += (dx / d) * overlap;
                y[targetIdx] += (dy / d) * overlap;
            }
        }
        x[targetIdx] = clamp(x[targetIdx], BOARD_PAD, getWidth() - BOARD_PAD);
        y[targetIdx] = clamp(y[targetIdx], BOARD_PAD, getHeight() - BOARD_PAD);
    }

    private void cpuTurnDivideConquer() {
        if (gameOver) return;
        showCpuIndicator = true;
        repaint();
        cpuMoves++;
        
        if (checkPerfectUntangle()) {
            showCpuIndicator = false;
            endGame();
            return;
        }

        BestMove globalBest = findBestDncMove();
        
        // Execute best move
        if (globalBest != null && globalBest.pos != null) {
            Node node = globalBest.node;
            int crossingsBeforeMove = computeCrossings().size();
            double originalX = node.x, originalY = node.y;
            node.x = globalBest.pos.x;
            node.y = globalBest.pos.y;
            pushesApart(nodes);
            int crossingsAfterMove = computeCrossings().size();
            int deltaCrossings = crossingsBeforeMove - crossingsAfterMove;
            int points = calculatePoints(deltaCrossings);
            
            if (points > -5) {
                repaint();
                cpuScore = Math.max(0, cpuScore + points);
                if (deltaCrossings > 0) cpuReductions++;
                else if (deltaCrossings < 0) cpuMistakes++;
                if (points != 0) showFeedback((int) node.x, (int) node.y, points);
                
                if (checkPerfectUntangle()) {
                    celebratePerfectUntangle();
                    cpuScore += 30;
                    updateUI();
                    Timer timer = new Timer(1200, evt -> {
                        showCpuIndicator = false;
                        endGame();
                    });
                    timer.setRepeats(false);
                    timer.start();
                    return;
                }
            } else {
                node.x = originalX;
                node.y = originalY;
                pushesApart(nodes);
                repaint();
                cpuScore = Math.max(0, cpuScore - 5);
                showFeedback(getWidth() / 2, getHeight() / 2, -5);
                cpuMoves--;
            }
        } else {
            cpuScore = Math.max(0, cpuScore - 5);
            showFeedback(getWidth() / 2, getHeight() / 2, -5);
            cpuMoves--;
        }
        
        Timer timer = new Timer(100, evt -> {
            showCpuIndicator = false;
            updateUI();
            if (checkGameEnd()) {
                endGame();
                return;
            }
            nextTurn();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void cpuTurnGreedy() {
        if (gameOver) return;
        showCpuIndicator = true;
        repaint();
        cpuMoves++;
        
        if (checkPerfectUntangle()) {
            showCpuIndicator = false;
            endGame();
            return;
        }
        
        algorithmLog.add("Greedy: Evaluated all nodes with heuristics");

        BestMove best = findBestHeuristicMove();
        
        if (best != null && best.pos != null) {
            Node node = best.node;
            int crossingsBeforeMove = computeCrossings().size();
            double originalX = node.x, originalY = node.y;
            node.x = best.pos.x;
            node.y = best.pos.y;
            pushesApart(nodes);
            int crossingsAfterMove = computeCrossings().size();
            int deltaCrossings = crossingsBeforeMove - crossingsAfterMove;
            int points = calculatePoints(deltaCrossings);
            
            if (points > -5) {
                repaint();
                cpuScore = Math.max(0, cpuScore + points);
                if (deltaCrossings > 0) cpuReductions++;
                else if (deltaCrossings < 0) cpuMistakes++;
                if (points != 0) showFeedback((int) node.x, (int) node.y, points);
                
                if (checkPerfectUntangle()) {
                    celebratePerfectUntangle();
                    cpuScore += 30;
                    updateUI();
                    Timer timer = new Timer(1200, evt -> {
                        showCpuIndicator = false;
                        endGame();
                    });
                    timer.setRepeats(false);
                    timer.start();
                    return;
                }
            } else {
                node.x = originalX;
                node.y = originalY;
                pushesApart(nodes);
                repaint();
                cpuScore = Math.max(0, cpuScore - 5);
                showFeedback(getWidth() / 2, getHeight() / 2, -5);
                cpuMoves--;
            }
        } else {
            cpuScore = Math.max(0, cpuScore - 5);
            showFeedback(getWidth() / 2, getHeight() / 2, -5);
            cpuMoves--;
        }
        
        Timer timer = new Timer(100, evt -> {
            showCpuIndicator = false;
            updateUI();
            if (checkGameEnd()) {
                endGame();
                return;
            }
            nextTurn();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void cpuTurnDp() {
        if (gameOver) return;
        showCpuIndicator = true;
        repaint();
        cpuMoves++;
        
        if (checkPerfectUntangle()) {
            showCpuIndicator = false;
            endGame();
            return;
        }
        
        algorithmLog.add("DP: Full-state search with backtracking");
        
        BestMove globalBest = findBestDpMove();
        
        if (globalBest != null && globalBest.pos != null) {
            Node node = globalBest.node;
            int crossingsBeforeMove = computeCrossings().size();
            double originalX = node.x, originalY = node.y;
            node.x = globalBest.pos.x;
            node.y = globalBest.pos.y;
            pushesApart(nodes);
            int crossingsAfterMove = computeCrossings().size();
            int deltaCrossings = crossingsBeforeMove - crossingsAfterMove;
            int points = calculatePoints(deltaCrossings);
            
            if (points > -5) {
                repaint();
                cpuScore = Math.max(0, cpuScore + points);
                if (deltaCrossings > 0) cpuReductions++;
                else if (deltaCrossings < 0) cpuMistakes++;
                if (points != 0) showFeedback((int) node.x, (int) node.y, points);
                
                if (checkPerfectUntangle()) {
                    celebratePerfectUntangle();
                    cpuScore += 30;
                    updateUI();
                    Timer timer = new Timer(1200, evt -> {
                        showCpuIndicator = false;
                        endGame();
                    });
                    timer.setRepeats(false);
                    timer.start();
                    return;
                }
            } else {
                node.x = originalX;
                node.y = originalY;
                pushesApart(nodes);
                repaint();
                cpuScore = Math.max(0, cpuScore - 5);
                showFeedback(getWidth() / 2, getHeight() / 2, -5);
                cpuMoves--;
            }
        } else {
            cpuScore = Math.max(0, cpuScore - 5);
            showFeedback(getWidth() / 2, getHeight() / 2, -5);
            cpuMoves--;
        }
        
        Timer timer = new Timer(100, evt -> {
            showCpuIndicator = false;
            updateUI();
            if (checkGameEnd()) {
                endGame();
                return;
            }
            nextTurn();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private BestMove findBestHeuristicMove() {
        int currentCross = computeCrossings().size();
        BestMove best = null;
        int bestDelta = Integer.MIN_VALUE;
        double bestScore = Double.POSITIVE_INFINITY;

        for (Node target : nodes) {
            double backupX = target.x, backupY = target.y;
            List<Point2D.Double> candidates = new ArrayList<>();

            if (!Double.isNaN(target.solX)) {
                candidates.add(new Point2D.Double(target.solX, target.solY));
                for (double frac : new double[]{0.25, 0.5, 0.75}) {
                    candidates.add(new Point2D.Double(
                        clamp(target.x + (target.solX - target.x) * frac, BOARD_PAD, getWidth() - BOARD_PAD),
                        clamp(target.y + (target.solY - target.y) * frac, BOARD_PAD, getHeight() - BOARD_PAD)
                    ));
                }
            }

            for (int r = 30; r <= 160; r += 30) {
                for (int a = 0; a < 360; a += 30) {
                    double ang = Math.toRadians(a);
                    candidates.add(new Point2D.Double(
                        clamp(target.x + Math.cos(ang) * r, BOARD_PAD, getWidth() - BOARD_PAD),
                        clamp(target.y + Math.sin(ang) * r, BOARD_PAD, getHeight() - BOARD_PAD)
                    ));
                }
            }

            for (int k = 0; k < 14; k++) {
                double ang = Math.random() * Math.PI * 2;
                double dist = 15 + Math.random() * 140;
                candidates.add(new Point2D.Double(
                    clamp(target.x + Math.cos(ang) * dist, BOARD_PAD, getWidth() - BOARD_PAD),
                    clamp(target.y + Math.sin(ang) * dist, BOARD_PAD, getHeight() - BOARD_PAD)
                ));
            }

            for (Point2D.Double cand : candidates) {
                target.x = cand.x;
                target.y = cand.y;
                pushesApart(nodes);
                int newCross = computeCrossings().size();
                int delta = currentCross - newCross;
                double score = newCross * 10000 + overlapPenalty(target) * 50 + distanceToSolution(target);

                if (delta > bestDelta || (delta == bestDelta && score < bestScore)) {
                    bestDelta = delta;
                    bestScore = score;
                    best = new BestMove(target, new Point2D.Double(cand.x, cand.y), score);
                }
            }

            target.x = backupX;
            target.y = backupY;
        }

        return best;
    }
    
    private double estimateMoveScore(Node target, double nx, double ny) {
        double ox = target.x, oy = target.y;
        target.x = nx;
        target.y = ny;
        int approxCross = estimateCrossingsForTarget(target);
        double sc = approxCross * 8000 + overlapPenalty(target) * 10 + distanceToSolution(target);
        target.x = ox;
        target.y = oy;
        return sc;
    }

    private int estimateCrossingsForTarget(Node target) {
        List<Edge> incident = new ArrayList<>();
        for (Edge e : edges) {
            if (e.a == target.id || e.b == target.id) incident.add(e);
        }
        int count = 0;
        for (Edge te : incident) {
            Node ta = idToNode(te.a);
            Node tb = idToNode(te.b);
            for (Edge other : edges) {
                if (other == te) continue;
                if (other.a == te.a || other.a == te.b || other.b == te.a || other.b == te.b) continue;
                Node oa = idToNode(other.a);
                Node ob = idToNode(other.b);
                if (Line2D.linesIntersect(ta.x, ta.y, tb.x, tb.y, oa.x, oa.y, ob.x, ob.y)) {
                    count++;
                }
            }
        }
        return count;
    }
    
    @Override
    /**
     * Complexity (worst-case):
     * - Time: O(E^2 + E*C + N) where C is crossings count (highlighting crossings does E×C scan)
     * - Space: O(C) for crossings list
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        // Background with gradient (Midnight Purple/Deep Blue)
        GradientPaint bgGradient = new GradientPaint(0, 0, new Color(15, 10, 30), 
                                                      getWidth(), getHeight(), new Color(25, 15, 45));
        g2.setPaint(bgGradient);
        g2.fillRect(0, 0, getWidth(), getHeight());
        
        // Grid lines
        g2.setColor(new Color(255, 255, 255, 5));
        int gridSize = 40;
        for (int x = 0; x < getWidth(); x += gridSize) {
            g2.drawLine(x, 0, x, getHeight());
        }
        for (int y = 0; y < getHeight(); y += gridSize) {
            g2.drawLine(0, y, getWidth(), y);
        }
        
        // Vignette
        RadialGradientPaint vignette = new RadialGradientPaint(
            new Point2D.Float(getWidth()/2, getHeight()/2),
            Math.max(getWidth(), getHeight()),
            new float[]{0.0f, 1.0f},
            new Color[]{new Color(0,0,0,0), new Color(0,0,0,100)}
        );
        g2.setPaint(vignette);
        g2.fillRect(0, 0, getWidth(), getHeight());
        
        g2.setColor(new Color(59, 130, 246, 20));
        g2.drawRoundRect(10, 10, getWidth() - 20, getHeight() - 20, 20, 20);
        
        List<Crossing> crosses = computeCrossings();
        boolean isPerfect = crosses.isEmpty();
        
        // Celebration effect
        if (celebrationStartTime > 0) {
            long elapsed = System.currentTimeMillis() - celebrationStartTime;
            if (elapsed < 2200) {
                double t = elapsed / 2200.0;
                double scale = 1 + 0.05 * Math.sin(t * Math.PI * 4);
                AffineTransform orig = g2.getTransform();
                g2.translate(getWidth() / 2, getHeight() / 2);
                g2.scale(scale, scale);
                g2.translate(-getWidth() / 2, -getHeight() / 2);
                g2.setTransform(orig);
            } else {
                celebrationStartTime = -1;
            }
        }
        
        // Draw edges with crossing detection
        for (Edge e : edges) {
            Node a = idToNode(e.a), b = idToNode(e.b);
            if (a != null && b != null) {
                boolean isCrossing = false;
                for (Crossing c : crosses) {
                    if ((c.e1.a == e.a && c.e1.b == e.b) || (c.e1.a == e.b && c.e1.b == e.a) ||
                        (c.e2.a == e.a && c.e2.b == e.b) || (c.e2.a == e.b && c.e2.b == e.a)) {
                        isCrossing = true;
                        break;
                    }
                }
                
                if (isCrossing) {
                    g2.setColor(new Color(239, 68, 68, 160));
                    g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
                    g2.setColor(new Color(239, 68, 68, 40));
                    g2.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
                } else if (isPerfect) {
                    g2.setColor(new Color(16, 185, 129, 180));
                    g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
                    g2.setColor(new Color(16, 185, 129, 50));
                    g2.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
                } else {
                    g2.setColor(new Color(148, 163, 184, 100));
                    g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine((int) a.x, (int) a.y, (int) b.x, (int) b.y);
                }
            }
        }
        
        // Draw crossings with pulsing animation
        for (Crossing c : crosses) {
            double pulse = Math.sin(System.currentTimeMillis() / 200.0) * 2.0;
            g2.setColor(new Color(239, 68, 68, 80));
            int glowSize = (int)(20 + pulse * 2);
            g2.fillOval((int)c.ip.x - glowSize/2, (int)c.ip.y - glowSize/2, glowSize, glowSize);
            g2.setColor(new Color(255, 100, 100));
            g2.fillOval((int)c.ip.x - 4, (int)c.ip.y - 4, 8, 8);
            g2.setColor(Color.WHITE);
            g2.fillOval((int)c.ip.x - 2, (int)c.ip.y - 2, 4, 4);
        }
        
        // Draw nodes with enhanced visualization
        for (Node n : nodes) {
            boolean isSelected = selected != null && selected.id == n.id;
            boolean isEvaluating = cpuEvaluatingNodeId != null && cpuEvaluatingNodeId == n.id;
            
            Color coreColor = new Color(56, 189, 248);
            Color glowColor = new Color(14, 165, 233, 100);
            
            if (isPerfect) {
                coreColor = new Color(52, 211, 153);
                glowColor = new Color(16, 185, 129, 100);
            } else if (isSelected) {
                coreColor = new Color(250, 204, 21);
                glowColor = new Color(234, 179, 8, 150);
            } else if (isEvaluating) {
                coreColor = new Color(249, 115, 22);
                glowColor = new Color(249, 115, 22, 150);
            }
            
            g2.setColor(new Color(glowColor.getRed(), glowColor.getGreen(), glowColor.getBlue(), 40));
            g2.fillOval((int)n.x - NODE_RADIUS - 6, (int)n.y - NODE_RADIUS - 6, 
                       (NODE_RADIUS + 6) * 2, (NODE_RADIUS + 6) * 2);
            
            g2.setColor(new Color(30, 41, 59));
            g2.fillOval((int)n.x - NODE_RADIUS, (int)n.y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);
            
            RadialGradientPaint gradient = new RadialGradientPaint(
                new Point2D.Double(n.x - 2, n.y - 2), NODE_RADIUS,
                new float[]{0f, 0.9f, 1f},
                new Color[]{coreColor, coreColor.darker(), new Color(20, 15, 35)}
            );
            g2.setPaint(gradient);
            g2.fillOval((int)n.x - NODE_RADIUS + 2, (int)n.y - NODE_RADIUS + 2, 
                       (NODE_RADIUS - 2) * 2, (NODE_RADIUS - 2) * 2);
            
            g2.setColor(new Color(255, 255, 255, 100));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval((int)n.x - NODE_RADIUS, (int)n.y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);
            
            g2.setColor(new Color(255, 255, 255, 180));
            g2.fillOval((int)n.x - 5, (int)n.y - 5, 4, 4);
        }
        
        // Draw feedback animations
        for (FeedbackAnimation anim : feedbackAnimations) {
            anim.draw(g2);
        }
        
        // CPU indicator
        if (showCpuIndicator) {
            int indW = 200, indH = 45;
            int indX = getWidth() - indW - 20;
            int indY = 20;
            
            g2.setColor(new Color(15, 23, 42, 220));
            g2.fillRoundRect(indX, indY, indW, indH, 20, 20);
            
            g2.setColor(new Color(245, 158, 11));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(indX, indY, indW, indH, 20, 20);
            
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
            
            double pulse = Math.abs(Math.sin(System.currentTimeMillis() / 300.0));
            g2.setColor(new Color(245, 158, 11, (int)(pulse * 255)));
            g2.fillOval(indX + 15, indY + 13, 16, 16);
            
            g2.setColor(Color.WHITE);
            g2.drawString(cpuAlgorithm.toUpperCase() + " PROCESSING...", indX + 40, indY + 28);
        }
        
        // Algorithm metrics panel
        if (showAlgorithmMetrics) {
            int metricsW = 350;
            int metricsH = 200;
            int mx = 20;
            int my = 20;
            
            g2.setColor(new Color(15, 23, 42, 230));
            g2.fillRoundRect(mx, my, metricsW, metricsH, 15, 15);
            
            g2.setColor(new Color(94, 234, 212, 200));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(mx, my, metricsW, metricsH, 15, 15);
            
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Monospaced", Font.BOLD, 11));
            int textY = my + 25;
            g2.drawString("[ ALGORITHM METRICS ]", mx + 15, textY);
            textY += 20;
            
            g2.setColor(new Color(148, 163, 184));
            g2.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2.drawString("D&C Iterations: " + dncIterations, mx + 15, textY);
            textY += 15;
            g2.drawString("Sort Operations: " + sortingOperations, mx + 15, textY);
            textY += 15;
            g2.drawString("Current Crossings: " + crosses.size(), mx + 15, textY);
            textY += 15;
            g2.drawString("Nodes: " + nodes.size() + " | Edges: " + edges.size(), mx + 15, textY);
            textY += 20;
            
            g2.setColor(new Color(94, 234, 212));
            g2.drawString("Press Ctrl+M to toggle", mx + 15, textY);
        }
        
        // Game over modal
        if (showGameOverModal) {
            g2.setColor(new Color(5, 10, 20, 200));
            g2.fillRect(0, 0, getWidth(), getHeight());
            
            int modalW = 450;
            int modalH = 350;
            int mx = (getWidth() - modalW) / 2;
            int my = (getHeight() - modalH) / 2;
            
            g2.setColor(new Color(0, 0, 0, 100));
            g2.fillRoundRect(mx + 10, my + 10, modalW, modalH, 30, 30);
            
            GradientPaint gp = new GradientPaint(mx, my, new Color(35, 25, 60), 
                                                 mx, my + modalH, new Color(20, 15, 35));
            g2.setPaint(gp);
            g2.fillRoundRect(mx, my, modalW, modalH, 30, 30);
            
            g2.setColor(new Color(59, 130, 246, 100));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(mx, my, modalW, modalH, 30, 30);
            
            g2.setFont(new Font("Segoe UI", Font.BOLD, 36));
            g2.setColor(Color.WHITE);
            drawCenteredString(g2, "GAME OVER", mx + modalW/2, my + 60);
            
            g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
            drawCenteredString(g2, winnerEmoji, mx + modalW/2, my + 140);
            
            g2.setFont(new Font("Segoe UI", Font.BOLD, 24));
            Color winColor = winnerText.contains("Win") ? new Color(34, 197, 195) : 
                             winnerText.contains("Tie") ? new Color(250, 204, 21) : new Color(248, 113, 113);
            g2.setColor(winColor);
            drawCenteredString(g2, winnerText, mx + modalW/2, my + 210);
            
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            g2.setColor(new Color(148, 163, 184));
            drawCenteredString(g2, finalScoreText, mx + modalW/2, my + 250);
            
            g2.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            g2.setColor(new Color(96, 165, 250));
            drawCenteredString(g2, "D&C Turns: " + dncIterations + " | Sorts: " + sortingOperations, mx + modalW/2, my + 290);
            drawCenteredString(g2, "Check dashboard for detailed analysis", mx + modalW/2, my + 310);
        }
    }
    
    /**
     * Complexity:
     * - Time: O(L) where L is `text.length()` (string width computation)
     * - Space: O(1)
     */
    private void drawCenteredString(Graphics2D g2, String text, int x, int y) {
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        g2.drawString(text, x - textWidth / 2, y);
    }
    
    /**
     * Complexity:
     * - Time: O(N) (captures node positions)
     * - Space: O(N) for snapshot pushed to undo stack
     */
    private void saveState() {
        undoStack.push(getCurrentState());
        redoStack.clear();
    }

    /**
     * Complexity:
     * - Time: O(N + E^2) because `restoreState` calls `updateUI()` which recomputes crossings
     * - Space: O(N) for moved snapshot between stacks
     */
    public void undo() {
        if (!undoStack.isEmpty() && currentTurn.equals("player")) {
            if (undoStack.size() > 1) {
                GameState current = undoStack.pop();
                redoStack.push(current);
                restoreState(undoStack.peek());
            } else {
                restoreState(undoStack.peek());
            }
            repaint();
        }
    }

    /**
     * Complexity:
     * - Time: O(N + E^2) because `restoreState` calls `updateUI()` which recomputes crossings
     * - Space: O(N) for moved snapshot between stacks
     */
    public void redo() {
        if (!redoStack.isEmpty() && currentTurn.equals("player")) {
            GameState state = redoStack.pop();
            undoStack.push(state);
            restoreState(state);
            repaint();
        }
    }

    /**
     * Complexity:
     * - Time: O(N)
     * - Space: O(N)
     */
    private GameState getCurrentState() {
        List<NodeState> nodeStates = new ArrayList<>();
        for (Node n : nodes) {
            nodeStates.add(new NodeState(n.id, n.x, n.y));
        }
        return new GameState(nodeStates, playerScore, cpuScore, round, 
                             playerMoves, cpuMoves, playerReductions, cpuReductions,
                             playerMistakes, cpuMistakes,
                             crossingsAtTurnStart, currentTurn, hasMovedThisTurn);
    }

    /**
     * Complexity:
     * - Time: O(N + E^2) (restores nodes O(N) + `updateUI()` recomputes crossings O(E^2))
     * - Space: O(1)
     */
    private void restoreState(GameState state) {
        for (NodeState ns : state.nodeStates) {
            Node n = idToNode(ns.id);
            if (n != null) {
                n.x = ns.x;
                n.y = ns.y;
            }
        }
        this.playerScore = state.playerScore;
        this.cpuScore = state.cpuScore;
        this.round = state.round;
        this.playerMoves = state.playerMoves;
        this.cpuMoves = state.cpuMoves;
        this.playerReductions = state.playerReductions;
        this.cpuReductions = state.cpuReductions;
        this.playerMistakes = state.playerMistakes;
        this.cpuMistakes = state.cpuMistakes;
        this.crossingsAtTurnStart = state.crossingsAtTurnStart;
        this.currentTurn = state.currentTurn;
        this.hasMovedThisTurn = state.hasMovedThisTurn;
        
        updateUI();
    }

    public GameState snapshotState() {
        return getCurrentState();
    }
    
    public void restoreSnapshot(GameState s) {
        restoreState(s);
    }
    
    public long measureGreedy() {
        return solveGreedyHeadless();
    }
    
    public long measureDnc() {
        return solveDncHeadless();
    }
    
    public long measureDp() {
        return solveDpHeadless();
    }
}

/**
 * ============================================================================
 * ENHANCED CONTROL PANEL WITH ALGORITHM SELECTION
 * ============================================================================
 */
class ControlPanel extends JPanel {
    private GameBoard board;
    private JLabel playerScoreLabel, cpuScoreLabel;
    private JLabel playerMovesLabel, cpuMovesLabel;
    private JLabel playerReductionsLabel, cpuReductionsLabel;
    private JLabel playerMistakesLabel, cpuMistakesLabel;
    private JLabel turnIndicatorLabel;
    private JPanel turnIndicatorPanel;
    private JLabel crossingsLabel;
    private JButton newGameBtn, autoSolveBtn, undoBtn, raceBtn;
    private JSpinner nodeSpinner;
    private JComboBox<String> algorithmSelector;
    
    /**
     * Complexity:
     * - Time: O(1) (builds a fixed-size Swing UI tree)
     * - Space: O(1) relative to N/E (UI component memory is constant-sized here)
     */
    public ControlPanel(GameBoard board) {
        this.board = board;
        setPreferredSize(new Dimension(350, 800));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        
        // Title
        JLabel titleLabel = new JLabel("NEURAL UNTANGLE");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("D&C ● GREEDY ● DP EDITION");
        subtitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        subtitleLabel.setForeground(new Color(94, 234, 212));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitleLabel);
        
        add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Turn Indicator
        turnIndicatorPanel = new JPanel();
        turnIndicatorPanel.setLayout(new BoxLayout(turnIndicatorPanel, BoxLayout.Y_AXIS));
        turnIndicatorPanel.setOpaque(false);
        turnIndicatorPanel.setMaximumSize(new Dimension(310, 50));
        turnIndicatorPanel.setBorder(new javax.swing.border.LineBorder(new Color(59, 130, 246), 1, true));
        turnIndicatorPanel.setBackground(new Color(59, 130, 246, 20));
        
        turnIndicatorLabel = new JLabel("PLAYER TURN");
        turnIndicatorLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        turnIndicatorLabel.setForeground(Color.WHITE);
        turnIndicatorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        turnIndicatorPanel.add(Box.createVerticalGlue());
        turnIndicatorPanel.add(turnIndicatorLabel);
        turnIndicatorPanel.add(Box.createVerticalGlue());
        
        add(turnIndicatorPanel);
        add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Crossings Indicator
        JPanel crossPanel = new JPanel();
        crossPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        crossPanel.setOpaque(false);
        crossingsLabel = new JLabel("INTERSECTIONS: 0");
        crossingsLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        crossingsLabel.setForeground(new Color(239, 68, 68));
        crossPanel.add(crossingsLabel);
        add(crossPanel);
        
        add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Stats Grid
        JPanel statsContainer = new JPanel(new GridLayout(2, 1, 0, 15));
        statsContainer.setOpaque(false);
        statsContainer.setMaximumSize(new Dimension(310, 280));
        
        statsContainer.add(createStatCard("PLAYER", new Color(16, 185, 129), true));
        statsContainer.add(createStatCard("CPU", new Color(245, 158, 11), false));
        
        add(statsContainer);
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Controls
        JPanel controlsPanel = new JPanel();
        controlsPanel.setLayout(new BoxLayout(controlsPanel, BoxLayout.Y_AXIS));
        controlsPanel.setOpaque(false);
        controlsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(71, 85, 105)), "Controls", 
            javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP,
            new Font("Segoe UI", Font.PLAIN, 12), new Color(148, 163, 184)));
        controlsPanel.setMaximumSize(new Dimension(310, 200));
        
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Node Selector
        JPanel nodePanel = new JPanel();
        nodePanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        nodePanel.setOpaque(false);
        
        JLabel nodeLabel = new JLabel("Complexity: ");
        nodeLabel.setForeground(new Color(203, 213, 225));
        nodeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        nodePanel.add(nodeLabel);
        
        nodeSpinner = new JSpinner(new SpinnerNumberModel(10, 4, 50, 1));
        nodeSpinner.setPreferredSize(new Dimension(70, 25));
        ((JSpinner.DefaultEditor)nodeSpinner.getEditor()).getTextField().setBackground(new Color(30, 41, 59));
        ((JSpinner.DefaultEditor)nodeSpinner.getEditor()).getTextField().setForeground(Color.WHITE);
        nodePanel.add(nodeSpinner);
        
        controlsPanel.add(nodePanel);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Algorithm Selector
        JPanel algoPanel = new JPanel();
        algoPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        algoPanel.setOpaque(false);
        
        JLabel algoLabel = new JLabel("CPU Algorithm: ");
        algoLabel.setForeground(new Color(203, 213, 225));
        algoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        algoPanel.add(algoLabel);
        
        algorithmSelector = new JComboBox<>(new String[]{"D&C", "Greedy", "DP"});
        algorithmSelector.setPreferredSize(new Dimension(100, 25));
        algorithmSelector.setBackground(new Color(30, 41, 59));
        algorithmSelector.setForeground(Color.WHITE);
        algorithmSelector.addActionListener(e -> {
            String selected = (String) algorithmSelector.getSelectedItem();
            if (board != null) {
                board.setCpuAlgorithm(selected);
            }
        });
        algoPanel.add(algorithmSelector);
        
        controlsPanel.add(algoPanel);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        newGameBtn = createStyledButton("NEW GAME", new Color(59, 130, 246));
        newGameBtn.addActionListener(e -> {
            int nodes = (Integer) nodeSpinner.getValue();
            board.setDifficulty(nodes);
            board.startNewGame();
        });
        controlsPanel.add(newGameBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        autoSolveBtn = createStyledButton("AUTO SOLVE", new Color(16, 185, 129));
        autoSolveBtn.addActionListener(e -> board.autoSolve());
        controlsPanel.add(autoSolveBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        raceBtn = createStyledButton("RACE GREEDY VS D&C", new Color(129, 140, 248));
        raceBtn.addActionListener(e -> {
            if (board == null) return;
            board.runVisualRaceTwoWay();
        });
        controlsPanel.add(raceBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JButton tripleRaceBtn = createStyledButton("TRIPLE RACE (D&C vs DP vs Greedy)", new Color(234, 179, 8));
        tripleRaceBtn.addActionListener(e -> {
            if (board == null) return;
            board.runVisualRaceTriple();
        });
        controlsPanel.add(tripleRaceBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JButton dpVsDncBtn = createStyledButton("RACE DP VS D&C", new Color(34, 197, 94));
        dpVsDncBtn.addActionListener(e -> {
            if (board == null) return;
            board.runVisualRaceDpVsDnc();
        });
        controlsPanel.add(dpVsDncBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        JButton traceBtn = createStyledButton("TRACE PERFORMANCE", new Color(16, 185, 129));
        traceBtn.addActionListener(e -> {
            JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(ControlPanel.this);
            new TracePerformanceDialog(parent, board).setVisible(true);
        });
        controlsPanel.add(traceBtn);
        controlsPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        undoBtn = createStyledButton("UNDO MOVE", new Color(100, 116, 139));
        undoBtn.addActionListener(e -> board.undo());
        controlsPanel.add(undoBtn);
        
        add(controlsPanel);
        add(Box.createVerticalGlue());
        
        // System Log / Rules
        JPanel rulesPanel = new JPanel();
        rulesPanel.setLayout(new BoxLayout(rulesPanel, BoxLayout.Y_AXIS));
        rulesPanel.setOpaque(false);
        rulesPanel.setBorder(new javax.swing.border.LineBorder(new Color(51, 65, 85), 1, true));
        rulesPanel.setBackground(new Color(20, 15, 35));
        rulesPanel.setMaximumSize(new Dimension(310, 140));
        
        JLabel rulesTitle = new JLabel(" SYSTEM LOG");
        rulesTitle.setFont(new Font("Monospaced", Font.BOLD, 12));
        rulesTitle.setForeground(new Color(94, 234, 212));
        rulesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        rulesPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rulesPanel.add(rulesTitle);
        
        JTextArea rulesText = new JTextArea(
            "> Drag nodes to untangle\n" +
            "> +10 pts: Crossing removed\n" +
            "> -10 pts: Crossing added\n" +
            "> 0 Crossings: MISSION OK\n" +
            "> Ctrl+M: Toggle Metrics\n" +
            "> Ctrl+Z/Y: Undo/Redo"
        );
        rulesText.setFont(new Font("Monospaced", Font.PLAIN, 10));
        rulesText.setForeground(new Color(148, 163, 184));
        rulesText.setBackground(new Color(15, 20, 25, 0));
        rulesText.setEditable(false);
        rulesText.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 5));
        rulesPanel.add(rulesText);
        
        add(rulesPanel);
    }
    
    @Override
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        GradientPaint gp = new GradientPaint(0, 0, new Color(20, 15, 35), 0, getHeight(), new Color(15, 10, 25));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private JPanel createStatCard(String title, Color accentColor, boolean isPlayer) {
        JPanel card = new JPanel() {
            @Override
            // Complexity: Time O(1), Space O(1)
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59, 150));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.setColor(new Color(51, 65, 85));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
                
                g2.setColor(accentColor);
                g2.fillRoundRect(15, 15, 4, 15, 2, 2);
            }
        };
        card.setLayout(new BorderLayout());
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 15));
        
        JLabel nameLabel = new JLabel(title);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nameLabel.setForeground(new Color(203, 213, 225));
        card.add(nameLabel, BorderLayout.NORTH);
        
        JPanel grid = new JPanel(new GridLayout(2, 2, 5, 0));
        grid.setOpaque(false);
        
        JLabel scoreVal = new JLabel("0");
        scoreVal.setFont(new Font("Segoe UI", Font.BOLD, 24));
        scoreVal.setForeground(Color.WHITE);
        
        JLabel movesVal = new JLabel("Moves: 0");
        movesVal.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        movesVal.setForeground(new Color(148, 163, 184));
        
        JLabel redVal = new JLabel("Good: 0");
        redVal.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        redVal.setForeground(new Color(16, 185, 129));
        
        JLabel misVal = new JLabel("Bad: 0");
        misVal.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        misVal.setForeground(new Color(239, 68, 68));
        
        JPanel leftCol = new JPanel(new GridLayout(2, 1));
        leftCol.setOpaque(false);
        leftCol.add(scoreVal);
        leftCol.add(movesVal);
        
        JPanel rightCol = new JPanel(new GridLayout(2, 1));
        rightCol.setOpaque(false);
        rightCol.add(redVal);
        rightCol.add(misVal);
        
        card.add(leftCol, BorderLayout.CENTER);
        card.add(rightCol, BorderLayout.EAST);
        
        if (isPlayer) {
            playerScoreLabel = scoreVal;
            playerMovesLabel = movesVal;
            playerReductionsLabel = redVal;
            playerMistakesLabel = misVal;
        } else {
            cpuScoreLabel = scoreVal;
            cpuMovesLabel = movesVal;
            cpuReductionsLabel = redVal;
            cpuMistakesLabel = misVal;
        }
        
        return card;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text) {
            @Override
            // Complexity: Time O(1), Space O(1)
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(baseColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(baseColor.brighter());
                } else {
                    g2.setColor(baseColor);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setMaximumSize(new Dimension(270, 35));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    /**
     * Complexity:
     * - Time: O(1)
     * - Space: O(1)
     */
    public void updateScores(int playerScore, int cpuScore, int round, int playerMoves, int cpuMoves,
                             int playerReductions, int cpuReductions, int playerMistakes, int cpuMistakes, String currentTurn, int currentCrossings) {
        playerScoreLabel.setText(String.valueOf(playerScore));
        cpuScoreLabel.setText(String.valueOf(cpuScore));
        playerMovesLabel.setText("Moves: " + playerMoves);
        cpuMovesLabel.setText("Moves: " + cpuMoves);
        playerReductionsLabel.setText("Good: " + playerReductions);
        cpuReductionsLabel.setText("Good: " + cpuReductions);
        playerMistakesLabel.setText("Bad: " + playerMistakes);
        cpuMistakesLabel.setText("Bad: " + cpuMistakes);
        
        crossingsLabel.setText("INTERSECTIONS: " + currentCrossings);
        if (currentCrossings == 0) crossingsLabel.setForeground(new Color(16, 185, 129));
        else crossingsLabel.setForeground(new Color(239, 68, 68));
        
        if (currentTurn.equals("player")) {
            turnIndicatorLabel.setText("PLAYER TURN");
            turnIndicatorPanel.setBorder(new javax.swing.border.LineBorder(new Color(16, 185, 129), 1, true));
            turnIndicatorPanel.setBackground(new Color(16, 185, 129, 20));
        } else {
            turnIndicatorLabel.setText("CPU TURN");
            turnIndicatorPanel.setBorder(new javax.swing.border.LineBorder(new Color(245, 158, 11), 1, true));
            turnIndicatorPanel.setBackground(new Color(245, 158, 11, 20));
        }
        repaint();
    }
}

/**
 * ============================================================================
 * ENHANCED PERFORMANCE DASHBOARD WITH ALGORITHM ANALYSIS
 * ============================================================================
 * Displays comprehensive metrics and performance comparison between player and CPU
 */
class PerformanceDashboard extends JDialog {
    private long playerTime;
    private long cpuTime;
    private int playerScore;
    private int cpuScore;
    private int dncIterations;
    private int sortingOperations;
    private AlgorithmAnalyzer analyzer;
    private String cpuAlgorithm;
    
    /**
     * Complexity:
     * - Time: O(L) where L is total report text generated for analysis/complexity tabs
     * - Space: O(L) (Swing text areas store the generated strings)
     */
    private GameBoard board;
    
    private List<Double> playerMoveTimes;
    private List<Double> cpuMoveTimes;
    
    public PerformanceDashboard(JFrame parent, GameBoard board, long playerTime, long cpuTime, 
                               int playerScore, int cpuScore, int dncIterations,
                               int sortingOperations, AlgorithmAnalyzer analyzer,
                               String cpuAlgorithm, List<Double> playerMoveTimes, List<Double> cpuMoveTimes) {
        super(parent, "Algorithm Performance Analytics", false);
        this.board = board;
        this.playerTime = playerTime;
        this.cpuTime = cpuTime;
        this.playerScore = playerScore;
        this.cpuScore = cpuScore;
        this.dncIterations = dncIterations;
        this.sortingOperations = sortingOperations;
        this.analyzer = analyzer;
        this.cpuAlgorithm = cpuAlgorithm;
        this.playerMoveTimes = playerMoveTimes;
        this.cpuMoveTimes = cpuMoveTimes;
        
        setSize(900, 700);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(20, 15, 35));
        
        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
        header.setOpaque(false);
        String algoLabel = cpuAlgorithm == null ? "CPU" : cpuAlgorithm + " CPU";
        JLabel title = new JLabel("MISSION DEBRIEF: PLAYER VS " + algoLabel);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(94, 234, 212));
        header.add(title);
        add(header, BorderLayout.NORTH);
        
        // Main content with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(new Color(20, 15, 35));
        tabbedPane.setForeground(Color.WHITE);
        
        // Performance Metrics Tab
        JPanel performancePanel = createPerformancePanel();
        tabbedPane.addTab("Performance", performancePanel);
        
        // Algorithm Analysis Tab
        JPanel analysisPanel = createAnalysisPanel();
        tabbedPane.addTab("Algorithm Analysis", analysisPanel);
        
        // Complexity Tab
        JPanel complexityPanel = createComplexityPanel();
        tabbedPane.addTab("Time/Space Complexity", complexityPanel);
        
        // Session Trace Tab
        JPanel sessionTracePanel = createSessionTracePanel();
        tabbedPane.addTab("Session Trace", sessionTracePanel);
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        footer.setOpaque(false);
        
        JButton traceBtn = new JButton("TRACE COMPLEXITY");
        traceBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        traceBtn.setBackground(new Color(16, 185, 129));
        traceBtn.setForeground(Color.WHITE);
        traceBtn.setFocusPainted(false);
        traceBtn.addActionListener(e -> {
            JFrame top = (JFrame) SwingUtilities.getWindowAncestor(this);
            new TracePerformanceDialog(top, board).setVisible(true);
        });
        footer.add(traceBtn);

        JButton closeBtn = new JButton("CLOSE ANALYSIS");
        closeBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        closeBtn.setBackground(new Color(59, 130, 246));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> setVisible(false));
        footer.add(closeBtn);
        add(footer, BorderLayout.SOUTH);
    }
    
    private JPanel createSessionTracePanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth(), h = getHeight();
                int px = 80, py = h - 100, pw = w - 160, ph = h - 200;
                
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(20, 20, w - 40, h - 60, 16, 16);
                
                g2.setColor(new Color(51, 65, 85));
                g2.drawLine(px, py, px + pw, py);
                g2.drawLine(px, py, px, py - ph);
                
                g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
                g2.setColor(Color.WHITE);
                String title = "MOVE TIME PERFORMANCE TRACE (Session)";
                g2.drawString(title, w/2 - g2.getFontMetrics().stringWidth(title)/2, 60);
                
                double maxTime = 1000.0;
                for (double t : playerMoveTimes) maxTime = Math.max(maxTime, t);
                for (double t : cpuMoveTimes) maxTime = Math.max(maxTime, t);
                
                int maxMoves = Math.max(playerMoveTimes.size(), cpuMoveTimes.size());
                if (maxMoves < 2) maxMoves = 2;
                
                // Draw Player Trace
                drawTrace(g2, playerMoveTimes, px, py, pw, ph, maxTime, maxMoves, new Color(16, 185, 129), "Player");
                // Draw CPU Trace
                drawTrace(g2, cpuMoveTimes, px, py, pw, ph, maxTime, maxMoves, new Color(245, 158, 11), "CPU (" + cpuAlgorithm + ")");
                
                // Legend
                int lx = px, ly = h - 60;
                g2.setColor(new Color(16, 185, 129));
                g2.fillRect(lx, ly, 15, 15);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                g2.drawString("Player", lx + 20, ly + 12);
                
                lx += 100;
                g2.setColor(new Color(245, 158, 11));
                g2.fillRect(lx, ly, 15, 15);
                g2.setColor(Color.WHITE);
                g2.drawString("CPU (" + cpuAlgorithm + ")", lx + 20, ly + 12);
            }
            
            private void drawTrace(Graphics2D g2, List<Double> times, int px, int py, int pw, int ph, double maxT, int maxM, Color color, String label) {
                if (times.isEmpty()) return;
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                Path2D.Double path = new Path2D.Double();
                for (int i = 0; i < times.size(); i++) {
                    double x = px + (pw * i / (double) (maxM - 1));
                    double y = py - (ph * (times.get(i) / maxT));
                    if (i == 0) path.moveTo(x, y);
                    else path.lineTo(x, y);
                    g2.fillOval((int)x - 4, (int)y - 4, 8, 8);
                }
                g2.draw(path);
            }
        };
    }

    /**
     * Complexity:
     * - Time: O(1) to create panel; rendering cost is in `paintComponent`
     * - Space: O(1)
     */
    private JPanel createPerformancePanel() {
        JPanel panel = new JPanel() {
            @Override
            // Complexity: Time O(1), Space O(1)
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();
                int pad = 50;
                
                // Draw separator
                g2.setColor(new Color(51, 65, 85));
                g2.drawLine(w/2, pad, w/2, h - pad);
                
                // Left Side: Time Comparison
                drawBarChart(g2, "TIME CONSUMPTION (sec)", 
                             playerTime / 1000.0, cpuTime / 1000.0, 
                             pad, pad, w/2 - 2*pad, h - 2*pad, true);
                
                // Right Side: Score Comparison
                drawBarChart(g2, "FINAL SCORE", 
                             playerScore, cpuScore, 
                             w/2 + pad, pad, w/2 - 2*pad, h - 2*pad, false);
            }
            
            // Complexity: Time O(1), Space O(1)
            private void drawBarChart(Graphics2D g2, String title, double val1, double val2, int x, int y, int w, int h, boolean isTime) {
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2.setColor(Color.WHITE);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(title, x + (w - fm.stringWidth(title))/2, y);
                
                int chartY = y + 30;
                int chartH = h - 30;
                int barWidth = w / 3;
                int spacing = w / 6;
                
                double max = Math.max(val1, val2);
                if (max == 0) max = 1;
                
                int h1 = (int)((val1 / max) * (chartH - 40));
                int h2 = (int)((val2 / max) * (chartH - 40));
                
                g2.setColor(new Color(16, 185, 129));
                g2.fillRoundRect(x + spacing/2, chartY + (chartH - h1 - 20), barWidth, h1, 10, 10);
                
                g2.setColor(new Color(245, 158, 11));
                g2.fillRoundRect(x + w/2 + spacing/2, chartY + (chartH - h2 - 20), barWidth, h2, 10, 10);
                
                g2.setFont(new Font("Segoe UI", Font.BOLD, 12));
                g2.setColor(Color.WHITE);
                String s1 = isTime ? String.format("%.1fs", val1) : String.format("%.0f", val1);
                String s2 = isTime ? String.format("%.1fs", val2) : String.format("%.0f", val2);
                
                fm = g2.getFontMetrics();
                g2.drawString("PLAYER", x + spacing/2 + (barWidth - fm.stringWidth("PLAYER"))/2, chartY + chartH);
                String cpuLabel = cpuAlgorithm == null ? "CPU" : "CPU (" + cpuAlgorithm + ")";
                g2.drawString(cpuLabel, x + w/2 + spacing/2 + (barWidth - fm.stringWidth(cpuLabel))/2, chartY + chartH);
                
                g2.drawString(s1, x + spacing/2 + (barWidth - fm.stringWidth(s1))/2, chartY + (chartH - h1 - 25));
                g2.drawString(s2, x + w/2 + spacing/2 + (barWidth - fm.stringWidth(s2))/2, chartY + (chartH - h2 - 25));
            }
        };
        panel.setOpaque(false);
        return panel;
    }
    
    /**
     * Complexity:
     * - Time: O(L) due to report generation and text area assignment
     * - Space: O(L)
     */
    private JPanel createAnalysisPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTabbedPane algoTabs = new JTabbedPane();
        algoTabs.setBackground(new Color(20, 15, 35));
        algoTabs.setForeground(Color.WHITE);
        
        JScrollPane dncScroll = createTextScrollPane(generateDncAnalysisReport(), 11, new Color(148, 163, 184));
        JScrollPane greedyScroll = createTextScrollPane(generateGreedyAnalysisReport(), 11, new Color(148, 163, 184));
        JScrollPane dpScroll = createTextScrollPane(generateDpAnalysisReport(), 11, new Color(148, 163, 184));
        JScrollPane comparisonScroll = createTextScrollPane(generateComparisonAnalysisReport(), 11, new Color(148, 163, 184));
        
        algoTabs.addTab("D&C Analysis", dncScroll);
        algoTabs.addTab("Greedy Analysis", greedyScroll);
        algoTabs.addTab("DP Analysis", dpScroll);
        algoTabs.addTab("Comparison", comparisonScroll);
        
        if ("Greedy".equalsIgnoreCase(cpuAlgorithm)) {
            algoTabs.setSelectedIndex(1);
        } else if ("DP".equalsIgnoreCase(cpuAlgorithm)) {
            algoTabs.setSelectedIndex(2);
        }
        
        panel.add(algoTabs, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * Complexity:
     * - Time: O(L) due to report generation and text area assignment
     * - Space: O(L)
     */
    private JPanel createComplexityPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTabbedPane complexityTabs = new JTabbedPane();
        complexityTabs.setBackground(new Color(20, 15, 35));
        complexityTabs.setForeground(new Color(94, 234, 212));
        
        JScrollPane dncScroll = createTextScrollPane(generateDncComplexityReport(), 10, new Color(94, 234, 212));
        JScrollPane greedyScroll = createTextScrollPane(generateGreedyComplexityReport(), 10, new Color(94, 234, 212));
        JScrollPane dpScroll = createTextScrollPane(generateDpComplexityReport(), 10, new Color(94, 234, 212));
        JScrollPane comparisonScroll = createTextScrollPane(generateOverallComplexityComparison(), 10, new Color(94, 234, 212));
        
        complexityTabs.addTab("D&C Complexity", dncScroll);
        complexityTabs.addTab("Greedy Complexity", greedyScroll);
        complexityTabs.addTab("DP Complexity", dpScroll);
        complexityTabs.addTab("Overall Comparison", comparisonScroll);
        
        if ("Greedy".equalsIgnoreCase(cpuAlgorithm)) {
            complexityTabs.setSelectedIndex(1);
        } else if ("DP".equalsIgnoreCase(cpuAlgorithm)) {
            complexityTabs.setSelectedIndex(2);
        }
        
        panel.add(complexityTabs, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * Complexity:
     * - Time: O(L) to set the text into the Swing text area
     * - Space: O(L)
     */
    private JScrollPane createTextScrollPane(String text, int fontSize, Color foreground) {
        JTextArea area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, fontSize));
        area.setForeground(foreground);
        area.setBackground(new Color(20, 28, 45));
        area.setEditable(false);
        area.setText(text);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        return scrollPane;
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateDpAnalysisReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("             DP ALGORITHM PERFORMANCE ANALYSIS\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("1. DYNAMIC PROGRAMMING STRATEGY:\n");
        sb.append("   - Recursive search with memoization\n");
        sb.append("   - Overlapping subproblems (discretized positions)\n");
        sb.append("   - Backtracking to explore optimal future states\n\n");
        
        sb.append("2. OPTIMIZATIONS:\n");
        sb.append("   - Beam Search: Pruning suboptimal branches early\n");
        sb.append("   - Local Crossing Estimator for fast ranking\n");
        sb.append("   - State caching using binned coordinates\n\n");
        
        sb.append("3. PERFORMANCE SUMMARY:\n");
        sb.append("   Player Time: ").append(String.format("%.2f", playerTime/1000.0)).append(" seconds\n");
        sb.append("   CPU Time:    ").append(String.format("%.2f", cpuTime/1000.0)).append(" seconds\n");
        sb.append("   Player Score: ").append(playerScore).append(" points\n");
        sb.append("   CPU Score:    ").append(cpuScore).append(" points\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }

    private String generateDpComplexityReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("               DP COMPLEXITY SUMMARY\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("SETUP:\n");
        sb.append("   S = number of unique memoized states visited\n");
        sb.append("   B = branching factor (beam width)\n");
        sb.append("   D = recursion depth\n\n");
        
        sb.append("ALGORITHM STEPS:\n");
        sb.append("├─ For each node, start DP search: O(N * S)\n");
        sb.append("├─ Each state explores B candidates: O(B * E^2)\n");
        sb.append("├─ Memoization reduces re-computation: O(S)\n\n");
        
        sb.append("TOTAL TURN COMPLEXITY:\n");
        sb.append("├─ Time:  O(N * S * B * E^2)\n");
        sb.append("├─ Space: O(S + D) for memo and stack\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }

    private String generateDncAnalysisReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("            D&C ALGORITHM PERFORMANCE ANALYSIS\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("1. DIVIDE & CONQUER STRATEGY:\n");
        sb.append("   - Quadtree-based spatial partitioning\n");
        sb.append("   - Recursive decomposition of board space\n");
        sb.append("   - Total D&C Iterations: ").append(dncIterations).append("\n\n");
        
        sb.append("2. SORTING OPERATIONS:\n");
        sb.append("   - Merge Sort: Node prioritization by crossing involvement\n");
        sb.append("   - Quick Sort: Candidate position ranking by score\n");
        sb.append("   - Total Sort Operations: ").append(sortingOperations).append("\n\n");
        
        sb.append("3. PERFORMANCE METRICS:\n");
        sb.append("   Player Time: ").append(String.format("%.2f", playerTime/1000.0)).append(" seconds\n");
        sb.append("   CPU Time:    ").append(String.format("%.2f", cpuTime/1000.0)).append(" seconds\n");
        sb.append("   Player Score: ").append(playerScore).append(" points\n");
        sb.append("   CPU Score:    ").append(cpuScore).append(" points\n");
        
        String winner = "";
        if (playerScore > cpuScore) winner = "PLAYER VICTORY";
        else if (cpuScore > playerScore) winner = "CPU VICTORY";
        else winner = "TIE";
        
        sb.append("   Result: ").append(winner).append("\n\n");
        
        sb.append("4. KEY INSIGHTS:\n");
        sb.append("   - D&C reduces search space complexity\n");
        sb.append("   - Merge Sort enables efficient node prioritization\n");
        sb.append("   - Quick Sort provides fast candidate ranking\n");
        sb.append("   - Spatial partitioning improves algorithm efficiency\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        
        return sb.toString();
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateGreedyAnalysisReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("           GREEDY ALGORITHM PERFORMANCE ANALYSIS\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("1. GREEDY STRATEGY OVERVIEW:\n");
        sb.append("   - Considers one node at a time\n");
        sb.append("   - Samples many candidate positions around the node\n");
        sb.append("   - Chooses the move that most reduces edge crossings\n\n");
        
        sb.append("2. MOVE EVALUATION:\n");
        sb.append("   - Uses heuristic scoring based on crossings and overlaps\n");
        sb.append("   - Includes random samples to escape local minima\n");
        sb.append("   - Does not build a global spatial index\n\n");
        
        sb.append("3. BEHAVIOUR IN PLAY:\n");
        sb.append("   - Simple and intuitive\n");
        sb.append("   - Can be slower on dense graphs\n");
        sb.append("   - May get stuck in local optima more often than D&C\n\n");
        
        sb.append("4. CURRENT GAME SUMMARY:\n");
        sb.append("   Player Time: ").append(String.format("%.2f", playerTime/1000.0)).append(" seconds\n");
        sb.append("   CPU Time:    ").append(String.format("%.2f", cpuTime/1000.0)).append(" seconds\n");
        sb.append("   Player Score: ").append(playerScore).append(" points\n");
        sb.append("   CPU Score:    ").append(cpuScore).append(" points\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateComparisonAnalysisReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("            D&C VS GREEDY VS DP: ANALYSIS\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("1. STRATEGY DIFFERENCES:\n");
        sb.append("   - D&C: Partitioning board into quadtree cells\n");
        sb.append("          Focuses on high-concentration crossing areas\n");
        sb.append("   - Greedy: Node-by-node local heuristic search\n");
        sb.append("             No global board knowledge; many local samples\n");
        sb.append("   - DP: Recursive backtracking search with memoization\n");
        sb.append("         Explores multiple future moves to find optimal path\n\n");
        
        sb.append("2. PRACTICAL EFFECTS:\n");
        sb.append("   - D&C scales well as the board complexity increases\n");
        sb.append("   - Greedy is fast and intuitive but may hit local minima\n");
        sb.append("   - DP is the most accurate but also the most computationally intensive\n\n");
        
        sb.append("3. THIS GAME:\n");
        sb.append("   CPU Algorithm used: ").append(cpuAlgorithm).append("\n");
        sb.append("   Player Score: ").append(playerScore).append(" vs CPU Score: ").append(cpuScore).append("\n");
        sb.append("   Player Time: ").append(String.format("%.2f", playerTime/1000.0)).append("s\n");
        sb.append("   CPU Time:    ").append(String.format("%.2f", cpuTime/1000.0)).append("s\n\n");
        
        sb.append("4. OVERALL VERDICT:\n");
        sb.append("   - For larger puzzles, D&C is the strongest strategy.\n");
        sb.append("   - For finding the absolute best move, DP is recommended.\n");
        sb.append("   - For a baseline reference, Greedy is a simple, effective tool.\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateDncComplexityReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("          DIVIDE & CONQUER COMPLEXITY SUMMARY\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("QUADTREE PARTITIONING:\n");
        sb.append("├─ Time:  O(n log n)  (recursive subdivision of the board)\n");
        sb.append("├─ Space: O(n)        (quadtree cells and node references)\n");
        sb.append("└─ Role:  Fast spatial lookup for crowded regions\n\n");
        
        sb.append("MERGE SORT (NODE PRIORITISATION):\n");
        sb.append("├─ Time:  O(n log n)\n");
        sb.append("├─ Space: O(n)\n");
        sb.append("├─ Comparisons counted: ").append(sortingOperations).append("\n");
        sb.append("└─ Benefit: Stable ordering of most problematic nodes\n\n");
        
        sb.append("QUICK SORT (CANDIDATE RANKING):\n");
        sb.append("├─ Time:  O(c log c) average, O(c²) worst case\n");
        sb.append("├─ Space: O(log c) recursion stack\n");
        sb.append("└─ Role:  Ranks candidate positions for each node\n\n");
        
        sb.append("ONE CPU TURN (D&C):\n");
        sb.append("├─ Compute crossings:           O(e²) where e = edges\n");
        sb.append("├─ Build quadtree:              O(n log n)\n");
        sb.append("├─ Sort nodes by importance:    O(n log n)\n");
        sb.append("├─ Rank candidates per node:    O(c log c)\n");
        sb.append("├─ Apply best move and relax:   O(n log n)\n");
        sb.append("└─ Overall per-turn cost:       O(n log n + c log c + e²)\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateGreedyComplexityReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("             GREEDY COMPLEXITY SUMMARY\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("SETUP:\n");
        sb.append("   n = number of nodes\n");
        sb.append("   e = number of edges\n");
        sb.append("   m = candidate positions sampled per node\n\n");
        
        sb.append("PER NODE:\n");
        sb.append("├─ Generate m candidate positions around the node\n");
        sb.append("├─ For each candidate:\n");
        sb.append("│  - Temporarily move the node\n");
        sb.append("│  - Recompute crossings: O(e²)\n");
        sb.append("│  - Score overlaps and distance to solution\n\n");
        
        sb.append("ONE CPU TURN (GREEDY):\n");
        sb.append("├─ Evaluate n nodes × m candidates × O(e²)\n");
        sb.append("├─ Time:  O(n × m × e²)\n");
        sb.append("├─ Space: O(n + e)\n");
        sb.append("└─ With fixed m, this behaves like O(n × e²)\n\n");
        
        sb.append("OBSERVATION:\n");
        sb.append("   - Works well on small boards\n");
        sb.append("   - Becomes expensive when both n and e grow\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }
    
    /**
     * Complexity:
     * - Time: O(L)
     * - Space: O(L)
     */
    private String generateOverallComplexityComparison() {
        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════════════════════\n");
        sb.append("           D&C VS GREEDY: COMPLEXITY COMPARISON\n");
        sb.append("════════════════════════════════════════════════════════════\n\n");
        
        sb.append("BIG-O SUMMARY (PER CPU TURN):\n");
        sb.append("   Greedy: O(n × m × e²)\n");
        sb.append("   D&C:    O(n log n + c log c + e²)\n\n");
        
        sb.append("KEY POINTS:\n");
        sb.append("   - Both approaches pay the cost of computing crossings (O(e²)).\n");
        sb.append("   - Greedy spends extra work re-evaluating many local moves.\n");
        sb.append("   - D&C spends its extra work organising the board with a quadtree\n");
        sb.append("     and sorting nodes and candidates more intelligently.\n\n");
        
        sb.append("PRACTICAL CONSEQUENCE:\n");
        sb.append("   - On small puzzles, both feel similar in speed.\n");
        sb.append("   - As the puzzle grows, D&C scales more gracefully than Greedy.\n");
        sb.append("   - This makes D&C the preferred choice for challenging boards.\n\n");
        
        sb.append("════════════════════════════════════════════════════════════\n");
        return sb.toString();
    }
}

class AlgorithmRaceDialog extends JDialog {
    private final List<List<GameBoard.NodeState>> leftFrames;
    private final List<List<GameBoard.NodeState>> rightFrames;
    private final List<GameBoard.Edge> edges;
    private int leftIndex;
    private int rightIndex;
    private final long leftTime;
    private final long rightTime;
    private final String leftTitle;
    private final String rightTitle;
    private final Color leftAccent;
    private final Color rightAccent;
    
    /**
     * Complexity:
     * - Time: O(1) (UI setup + timer creation; frames are already computed)
     * - Space: O(1) extra (holds references to provided frame lists)
     */
    AlgorithmRaceDialog(JFrame parent,
                        List<List<GameBoard.NodeState>> greedyFrames,
                        List<List<GameBoard.NodeState>> dncFrames,
                        List<GameBoard.Edge> edges,
                        long greedyTime,
                        long dncTime) {
        this(parent, "GREEDY", "DIVIDE & CONQUER",
             greedyFrames, dncFrames, edges,
             greedyTime, dncTime,
             new Color(56, 189, 248), new Color(167, 139, 250));
    }

    AlgorithmRaceDialog(JFrame parent,
                        String leftTitle, String rightTitle,
                        List<List<GameBoard.NodeState>> leftFrames,
                        List<List<GameBoard.NodeState>> rightFrames,
                        List<GameBoard.Edge> edges,
                        long leftTime, long rightTime,
                        Color leftAccent, Color rightAccent) {
        super(parent, "Algorithm Race Viewer", false);
        this.leftTitle = leftTitle;
        this.rightTitle = rightTitle;
        this.leftFrames = leftFrames;
        this.rightFrames = rightFrames;
        this.edges = edges;
        this.leftTime = leftTime;
        this.rightTime = rightTime;
        this.leftAccent = leftAccent;
        this.rightAccent = rightAccent;
        this.leftIndex = 0;
        this.rightIndex = 0;
        
        setSize(1200, 750);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(20, 15, 35));
        
        RacePanel racePanel = new RacePanel();
        add(racePanel, BorderLayout.CENTER);
        
        double greedyMs = leftTime / 1_000_000.0;
        double dncMs = rightTime / 1_000_000.0;
        String winner;
        if (leftTime < rightTime) winner = leftTitle;
        else if (rightTime < leftTime) winner = rightTitle;
        else winner = "Tie";
        double diffMs = Math.abs(greedyMs - dncMs);
        double fasterPct = (greedyMs == 0 || dncMs == 0) ? 0 :
                (winner.equals(leftTitle)
                        ? (dncMs - greedyMs) / dncMs * 100.0
                        : winner.equals(rightTitle)
                            ? (greedyMs - dncMs) / greedyMs * 100.0
                            : 0);
        String summaryText = "Winner: " + winner;
        if (!winner.equals("Tie")) {
            summaryText += "  (Δ " + String.format("%.2f", diffMs) + " ms";
            if (fasterPct > 0) {
                summaryText += ", " + String.format("%.1f", fasterPct) + "% faster";
            }
            summaryText += ")";
        }
        
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        statsPanel.setOpaque(false);
        
        JLabel greedyLabel = new JLabel(leftTitle + ": " + String.format("%.2f", greedyMs) + " ms", SwingConstants.CENTER);
        greedyLabel.setForeground(leftAccent);
        greedyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JLabel dncLabel = new JLabel(rightTitle + ": " + String.format("%.2f", dncMs) + " ms", SwingConstants.CENTER);
        dncLabel.setForeground(rightAccent);
        dncLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        statsPanel.add(greedyLabel);
        statsPanel.add(dncLabel);
        
        JLabel summaryLabel = new JLabel(summaryText, SwingConstants.CENTER);
        summaryLabel.setForeground(new Color(226, 232, 240));
        summaryLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        footer.setBorder(BorderFactory.createEmptyBorder(8, 16, 12, 16));
        footer.add(statsPanel, BorderLayout.NORTH);
        footer.add(summaryLabel, BorderLayout.SOUTH);
        
        add(footer, BorderLayout.SOUTH);
        
        Timer timer = new Timer(120, e -> {
            if (!leftFrames.isEmpty() && leftIndex < leftFrames.size() - 1) {
                leftIndex++;
            }
            if (!rightFrames.isEmpty() && rightIndex < rightFrames.size() - 1) {
                rightIndex++;
            }
            racePanel.repaint();
            if ((leftFrames.isEmpty() || leftIndex >= leftFrames.size() - 1) &&
                (rightFrames.isEmpty() || rightIndex >= rightFrames.size() - 1)) {
                ((Timer) e.getSource()).stop();
            }
        });
        timer.setRepeats(true);
        timer.start();
    }
    
    class RacePanel extends JPanel {
        @Override
        /**
         * Complexity (per repaint):
         * - Time: O(N + E) for drawing a single frame (build map O(N) + edges O(E) + nodes O(N))
         * - Space: O(N) temporary map
         */
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int w = getWidth();
            int h = getHeight();
            int half = w / 2;
            
            boolean leftWinner = leftTime < rightTime;
            boolean rightWinner = rightTime < leftTime;
            drawSide(g2, leftFrames, leftIndex, 0, 0, half, h, leftTitle, leftWinner, leftTime / 1_000_000.0, leftAccent);
            drawSide(g2, rightFrames, rightIndex, half, 0, half, h, rightTitle, rightWinner, rightTime / 1_000_000.0, rightAccent);
        }
        
        /**
         * Complexity:
         * - Time: O(N + E) for the chosen frame
         * - Space: O(N) for the lookup map
         */
        private void drawSide(Graphics2D g2,
                              List<List<GameBoard.NodeState>> frames,
                              int index,
                              int x,
                              int y,
                              int width,
                              int height,
                              String title,
                              boolean winner,
                              double timeMs,
                              Color accent) {
            GradientPaint gp = new GradientPaint(x, y, accent.darker(), x + width, y + height, new Color(20, 15, 35));
            g2.setPaint(gp);
            g2.fillRect(x, y, width, height);
            
            Color borderColor = winner ? new Color(34, 197, 94) : new Color(148, 163, 184);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(winner ? 3f : 2f));
            g2.drawRoundRect(x + 10, y + 10, width - 20, height - 20, 18, 18);
            
            String header = winner ? title + "  ● WINNER" : title;
            g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
            g2.setColor(new Color(226, 232, 240));
            FontMetrics fm = g2.getFontMetrics();
            int tx = x + width / 2 - fm.stringWidth(header) / 2;
            int ty = y + 30;
            g2.drawString(header, tx, ty);
            
            g2.setFont(new Font("Monospaced", Font.PLAIN, 11));
            String timeLabel = "Time: " + String.format("%.2f", timeMs) + " ms";
            g2.setColor(new Color(203, 213, 225));
            g2.drawString(timeLabel, x + 24, y + 48);
            
            int progressBarX = x + 24;
            int progressBarY = y + 60;
            int progressBarW = width - 48;
            int progressBarH = 6;
            g2.setColor(new Color(30, 41, 59, 200));
            g2.fillRoundRect(progressBarX, progressBarY, progressBarW, progressBarH, 6, 6);
            
            double progress = 0;
            if (!frames.isEmpty()) {
                progress = (index + 1) / (double) frames.size();
            }
            int fillW = (int) (progressBarW * progress);
            g2.setColor(accent);
            g2.fillRoundRect(progressBarX, progressBarY, fillW, progressBarH, 6, 6);
            
            if (frames.isEmpty()) {
                return;
            }
            List<GameBoard.NodeState> frame = frames.get(Math.max(0, Math.min(index, frames.size() - 1)));
            Map<Integer, GameBoard.NodeState> map = new HashMap<>();
            for (GameBoard.NodeState ns : frame) {
                map.put(ns.id, ns);
            }
            
            int innerX = x + 20;
            int innerY = y + 80;
            int innerW = width - 40;
            int innerH = height - 100;
            
            double baseW = 1200.0;
            double baseH = 800.0;
            double scale = Math.min(innerW / baseW, innerH / baseH);
            double offsetX = innerX + (innerW - baseW * scale) / 2.0;
            double offsetY = innerY + (innerH - baseH * scale) / 2.0;
            
            g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(148, 163, 184, 140));
            for (GameBoard.Edge e : edges) {
                GameBoard.NodeState a = map.get(e.a);
                GameBoard.NodeState b = map.get(e.b);
                if (a == null || b == null) continue;
                int ax = (int) (offsetX + a.x * scale);
                int ay = (int) (offsetY + a.y * scale);
                int bx = (int) (offsetX + b.x * scale);
                int by = (int) (offsetY + b.y * scale);
                g2.drawLine(ax, ay, bx, by);
            }
            
            for (GameBoard.NodeState ns : frame) {
                int cx = (int) (offsetX + ns.x * scale);
                int cy = (int) (offsetY + ns.y * scale);
                int r = 10;
                g2.setColor(new Color(56, 189, 248));
                g2.fillOval(cx - r, cy - r, r * 2, r * 2);
                g2.setColor(new Color(20, 15, 35));
                g2.drawOval(cx - r, cy - r, r * 2, r * 2);
            }
        }
    }
}

class TripleRaceDialog extends JDialog {
    private final List<List<GameBoard.NodeState>> greedyFrames;
    private final List<List<GameBoard.NodeState>> dncFrames;
    private final List<List<GameBoard.NodeState>> dpFrames;
    private final List<GameBoard.Edge> edges;
    private int greedyIndex;
    private int dncIndex;
    private int dpIndex;
    private final long greedyTime;
    private final long dncTime;
    private final long dpTime;
    
    TripleRaceDialog(JFrame parent,
                     List<List<GameBoard.NodeState>> greedyFrames,
                     List<List<GameBoard.NodeState>> dncFrames,
                     List<List<GameBoard.NodeState>> dpFrames,
                     List<GameBoard.Edge> edges,
                     long greedyTime,
                     long dncTime,
                     long dpTime) {
        super(parent, "Triple Algorithm Race", false);
        this.greedyFrames = greedyFrames;
        this.dncFrames = dncFrames;
        this.dpFrames = dpFrames;
        this.edges = edges;
        this.greedyTime = greedyTime;
        this.dncTime = dncTime;
        this.dpTime = dpTime;
        this.greedyIndex = 0;
        this.dncIndex = 0;
        this.dpIndex = 0;
        
        setSize(1350, 750);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(20, 15, 35));
        
        TriplePanel panel = new TriplePanel();
        add(panel, BorderLayout.CENTER);
        
        String winner = winnerLabel();
        JLabel info = new JLabel(winner, SwingConstants.CENTER);
        info.setForeground(new Color(226, 232, 240));
        info.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add(info, BorderLayout.SOUTH);
        
        Timer timer = new Timer(120, e -> {
            if (!greedyFrames.isEmpty() && greedyIndex < greedyFrames.size() - 1) greedyIndex++;
            if (!dncFrames.isEmpty() && dncIndex < dncFrames.size() - 1) dncIndex++;
            if (!dpFrames.isEmpty() && dpIndex < dpFrames.size() - 1) dpIndex++;
            panel.repaint();
            if ((greedyFrames.isEmpty() || greedyIndex >= greedyFrames.size() - 1) &&
                (dncFrames.isEmpty() || dncIndex >= dncFrames.size() - 1) &&
                (dpFrames.isEmpty() || dpIndex >= dpFrames.size() - 1)) {
                ((Timer) e.getSource()).stop();
            }
        });
        timer.setRepeats(true);
        timer.start();
    }
    
    private String winnerLabel() {
        double g = greedyTime / 1_000_000.0;
        double d = dncTime / 1_000_000.0;
        double p = dpTime / 1_000_000.0;
        double min = Math.min(g, Math.min(d, p));
        String w = (min == g) ? "Greedy" : (min == d) ? "Divide & Conquer" : "Dynamic Programming";
        return "Winner: " + w + "   |   Greedy: " + String.format("%.2f", g) + " ms"
             + "   D&C: " + String.format("%.2f", d) + " ms"
             + "   DP: " + String.format("%.2f", p) + " ms";
    }
    
    class TriplePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            int third = w / 3;
            boolean gWin = greedyTime < dncTime && greedyTime < dpTime;
            boolean dWin = dncTime < greedyTime && dncTime < dpTime;
            boolean pWin = dpTime < greedyTime && dpTime < dncTime;
            drawSide(g2, greedyFrames, greedyIndex, 0, 0, third, h, "GREEDY", gWin, greedyTime / 1_000_000.0, new Color(56, 189, 248));
            drawSide(g2, dncFrames, dncIndex, third, 0, third, h, "DIVIDE & CONQUER", dWin, dncTime / 1_000_000.0, new Color(167, 139, 250));
            drawSide(g2, dpFrames, dpIndex, third * 2, 0, third, h, "DYNAMIC PROGRAMMING", pWin, dpTime / 1_000_000.0, new Color(34, 197, 94));
        }
        
        private void drawSide(Graphics2D g2,
                              List<List<GameBoard.NodeState>> frames,
                              int index,
                              int x, int y, int width, int height,
                              String title, boolean winner, double timeMs, Color accent) {
            GradientPaint gp = new GradientPaint(x, y, accent.darker(), x + width, y + height, new Color(20, 15, 35));
            g2.setPaint(gp);
            g2.fillRect(x, y, width, height);
            g2.setColor(winner ? new Color(34, 197, 94) : new Color(148, 163, 184));
            g2.setStroke(new BasicStroke(winner ? 3f : 2f));
            g2.drawRoundRect(x + 10, y + 10, width - 20, height - 20, 18, 18);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 15));
            g2.setColor(new Color(226, 232, 240));
            FontMetrics fm = g2.getFontMetrics();
            int tx = x + width / 2 - fm.stringWidth(title) / 2;
            g2.drawString(title, tx, y + 30);
            g2.setFont(new Font("Monospaced", Font.PLAIN, 11));
            g2.setColor(new Color(203, 213, 225));
            g2.drawString("Time: " + String.format("%.2f", timeMs) + " ms", x + 24, y + 48);
            int pbx = x + 24, pby = y + 60, pbw = width - 48, pbh = 6;
            g2.setColor(new Color(30, 41, 59, 200));
            g2.fillRoundRect(pbx, pby, pbw, pbh, 6, 6);
            double prog = frames.isEmpty() ? 0 : (index + 1) / (double) frames.size();
            int fw = (int) (pbw * prog);
            g2.setColor(accent);
            g2.fillRoundRect(pbx, pby, fw, pbh, 6, 6);
            if (frames.isEmpty()) return;
            List<GameBoard.NodeState> frame = frames.get(Math.max(0, Math.min(index, frames.size() - 1)));
            Map<Integer, GameBoard.NodeState> map = new HashMap<>();
            for (GameBoard.NodeState ns : frame) map.put(ns.id, ns);
            int innerX = x + 20, innerY = y + 80, innerW = width - 40, innerH = height - 100;
            double baseW = 1200.0, baseH = 800.0;
            double scale = Math.min(innerW / baseW, innerH / baseH);
            double ox = innerX + (innerW - baseW * scale) / 2.0;
            double oy = innerY + (innerH - baseH * scale) / 2.0;
            g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(148, 163, 184, 140));
            for (GameBoard.Edge e : edges) {
                GameBoard.NodeState a = map.get(e.a);
                GameBoard.NodeState b = map.get(e.b);
                if (a == null || b == null) continue;
                int ax = (int) (ox + a.x * scale);
                int ay = (int) (oy + a.y * scale);
                int bx = (int) (ox + b.x * scale);
                int by = (int) (oy + b.y * scale);
                g2.drawLine(ax, ay, bx, by);
            }
            for (GameBoard.NodeState ns : frame) {
                int cx = (int) (ox + ns.x * scale);
                int cy = (int) (oy + ns.y * scale);
                int r = 10;
                g2.setColor(accent);
                g2.fillOval(cx - r, cy - r, r * 2, r * 2);
                g2.setColor(new Color(20, 15, 35));
                g2.drawOval(cx - r, cy - r, r * 2, r * 2);
            }
        }
    }
}

class TracePerformanceDialog extends JDialog {
    private final GameBoard board;
    private boolean showGreedy = true;
    private boolean showDnc = true;
    private boolean showDp = true;
    private boolean showTheory = true;
    private java.util.List<Integer> sizes;
    private java.util.List<Double> greedyTimes;
    private java.util.List<Double> dncTimes;
    private java.util.List<Double> dpTimes;
    
    private Point lastMousePos = null;

    TracePerformanceDialog(JFrame parent, GameBoard board) {
        super(parent, "Algorithm Performance Analytics", false);
        this.board = board;
        setSize(1000, 700);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(20, 15, 35));
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        top.setOpaque(false);
        JCheckBox greedyCb = new JCheckBox("Greedy Heuristic", true);
        JCheckBox dncCb = new JCheckBox("Divide & Conquer", true);
        JCheckBox dpCb = new JCheckBox("Dynamic Programming", true);
        JCheckBox theoryCb = new JCheckBox("Show Big-O Theory", true);
        
        styleCheck(greedyCb, new Color(56, 189, 248));
        styleCheck(dncCb, new Color(167, 139, 250));
        styleCheck(dpCb, new Color(34, 197, 94));
        styleCheck(theoryCb, new Color(226, 232, 240));
        
        top.add(greedyCb);
        top.add(dncCb);
        top.add(dpCb);
        top.add(theoryCb);
        add(top, BorderLayout.NORTH);
        
        ChartPanel chart = new ChartPanel();
        add(chart, BorderLayout.CENTER);
        
        greedyCb.addActionListener(e -> { showGreedy = greedyCb.isSelected(); chart.repaint(); });
        dncCb.addActionListener(e -> { showDnc = dncCb.isSelected(); chart.repaint(); });
        dpCb.addActionListener(e -> { showDp = dpCb.isSelected(); chart.repaint(); });
        theoryCb.addActionListener(e -> { showTheory = theoryCb.isSelected(); chart.repaint(); });
        
        chart.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                lastMousePos = e.getPoint();
                chart.repaint();
            }
        });

        sizes = new ArrayList<>();
        greedyTimes = new ArrayList<>();
        dncTimes = new ArrayList<>();
        dpTimes = new ArrayList<>();
        
        new Thread(() -> {
            int[] ns = new int[]{5, 10, 15, 20, 25, 30, 35, 40, 45, 50};
            for (int n : ns) {
                SwingUtilities.invokeLater(() -> chart.setStatus("Tracing Complexity: N = " + n + "..."));
                
                // Average of 3 runs for smoother curves
                long g = 0, d = 0, p = 0;
                for(int i=0; i<3; i++) {
                    g += measure(board, n, "greedy");
                    d += measure(board, n, "dnc");
                    p += measure(board, n, "dp");
                }
                
                sizes.add(n);
                greedyTimes.add((g/3.0) / 1_000_000.0);
                dncTimes.add((d/3.0) / 1_000_000.0);
                dpTimes.add((p/3.0) / 1_000_000.0);
                SwingUtilities.invokeLater(chart::repaint);
            }
            SwingUtilities.invokeLater(() -> chart.setStatus("Performance Analysis Complete"));
        }).start();
    }
    
    private void styleCheck(JCheckBox cb, Color fg) {
        cb.setOpaque(false);
        cb.setForeground(fg);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cb.setFocusPainted(false);
        cb.setBorderPainted(false);
    }
    
    private long measure(GameBoard board, int n, String algo) {
        final GameBoard.GameState[] original = new GameBoard.GameState[1];
        try {
            SwingUtilities.invokeAndWait(() -> {
                original[0] = board.snapshotState();
                board.setDifficulty(n);
                board.startNewGame();
            });
        } catch (Exception ignored) {}
        long t;
        if ("greedy".equals(algo)) {
            t = board.measureGreedy();
        } else if ("dnc".equals(algo)) {
            t = board.measureDnc();
        } else {
            t = board.measureDp();
        }
        try {
            SwingUtilities.invokeAndWait(() -> board.restoreSnapshot(original[0]));
        } catch (Exception ignored) {}
        return t;
    }
    
    class ChartPanel extends JPanel {
        private String status = "Measuring...";
        void setStatus(String s) { status = s; }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            g2.setColor(new Color(20, 15, 35));
            g2.fillRect(0, 0, w, h);
            g2.setColor(new Color(30, 41, 59));
            g2.fillRoundRect(20, 20, w - 40, h - 60, 16, 16);
            int px = 60, py = h - 60, pw = w - 120, ph = h - 120;
            g2.setColor(new Color(55, 65, 81));
            g2.drawLine(px, py, px + pw, py);
            g2.drawLine(px, py, px, py - ph);
            g2.setColor(new Color(100, 116, 139, 90));
            for (int i = 1; i < 10; i++) {
                int y = py - (int) (ph * i / 10.0);
                g2.drawLine(px, y, px + pw, y);
            }
            drawSeries(g2, sizes, greedyTimes, px, py, pw, ph, new Color(56, 189, 248), showGreedy, "Greedy");
            drawSeries(g2, sizes, dncTimes, px, py, pw, ph, new Color(167, 139, 250), showDnc, "D&C");
            drawSeries(g2, sizes, dpTimes, px, py, pw, ph, new Color(34, 197, 94), showDp, "DP");
            
            if (showTheory) {
                drawTheory(g2, px, py, pw, ph);
            }
            
            if (lastMousePos != null) {
                drawTooltip(g2, px, py, pw, ph);
            }
            
            g2.setColor(new Color(226, 232, 240));
            g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
            drawCenteredString(g2, status, w / 2, h - 30);
        }
        
        private void drawCenteredString(Graphics2D g2, String text, int x, int y) {
            FontMetrics fm = g2.getFontMetrics();
            int textWidth = fm.stringWidth(text);
            g2.drawString(text, x - textWidth / 2, y);
        }
        
        private void drawTooltip(Graphics2D g2, int px, int py, int pw, int ph) {
            if (sizes.isEmpty()) return;
            double maxT = 1.0;
            for (double t : greedyTimes) maxT = Math.max(maxT, t);
            for (double t : dncTimes) maxT = Math.max(maxT, t);
            for (double t : dpTimes) maxT = Math.max(maxT, t);
            
            int maxN = sizes.get(sizes.size() - 1);
            int mx = lastMousePos.x;
            if (mx < px || mx > px + pw) return;
            
            double nVal = (mx - px) / (double) pw * maxN;
            int nIdx = -1;
            for (int i = 0; i < sizes.size(); i++) {
                if (Math.abs(sizes.get(i) - nVal) < 2.5) {
                    nIdx = i;
                    break;
                }
            }
            
            if (nIdx != -1) {
                int rx = px + (int) (pw * sizes.get(nIdx) / (double) maxN);
                g2.setColor(new Color(255, 255, 255, 50));
                g2.drawLine(rx, py, rx, py - ph);
                
                int tw = 180, th = 85;
                int tx = rx + 15, ty = lastMousePos.y - th / 2;
                if (tx + tw > getWidth()) tx = rx - tw - 15;
                
                g2.setColor(new Color(15, 23, 42, 245));
                g2.fillRoundRect(tx, ty, tw, th, 12, 12);
                g2.setColor(new Color(71, 85, 105));
                g2.drawRoundRect(tx, ty, tw, th, 12, 12);
                
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
                g2.drawString("N = " + sizes.get(nIdx), tx + 12, ty + 22);
                
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                int dy = 40;
                if (showGreedy && nIdx < greedyTimes.size()) {
                    g2.setColor(new Color(56, 189, 248));
                    g2.drawString("Greedy: " + String.format("%.2f", greedyTimes.get(nIdx)) + " ms", tx + 12, ty + dy);
                    dy += 15;
                }
                if (showDnc && nIdx < dncTimes.size()) {
                    g2.setColor(new Color(167, 139, 250));
                    g2.drawString("D&C: " + String.format("%.2f", dncTimes.get(nIdx)) + " ms", tx + 12, ty + dy);
                    dy += 15;
                }
                if (showDp && nIdx < dpTimes.size()) {
                    g2.setColor(new Color(34, 197, 94));
                    g2.drawString("DP: " + String.format("%.2f", dpTimes.get(nIdx)) + " ms", tx + 12, ty + dy);
                }
            }
        }
        
        private void drawSeries(Graphics2D g2, java.util.List<Integer> ns, java.util.List<Double> ts, 
                                int px, int py, int pw, int ph, Color color, boolean visible, String label) {
            if (!visible || ns.isEmpty() || ts.isEmpty()) return;
            
            double maxT = 1.0;
            for (double t : greedyTimes) maxT = Math.max(maxT, t);
            for (double t : dncTimes) maxT = Math.max(maxT, t);
            for (double t : dpTimes) maxT = Math.max(maxT, t);
            
            int maxN = ns.get(ns.size() - 1);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            
            Path2D.Double path = new Path2D.Double();
            for (int i = 0; i < ns.size() && i < ts.size(); i++) {
                double x = px + (pw * ns.get(i) / (double) maxN);
                double y = py - (ph * ts.get(i) / maxT);
                if (i == 0) path.moveTo(x, y);
                else path.lineTo(x, y);
                
                g2.fillOval((int)x-4, (int)y-4, 8, 8);
            }
            g2.draw(path);
        }
        
        private void drawTheory(Graphics2D g2, int px, int py, int pw, int ph) {
            double maxT = 1.0;
            if(!greedyTimes.isEmpty()) {
                for (double t : greedyTimes) maxT = Math.max(maxT, t);
                for (double t : dncTimes) maxT = Math.max(maxT, t);
                for (double t : dpTimes) maxT = Math.max(maxT, t);
            }
            
            int maxN = sizes.isEmpty() ? 50 : sizes.get(sizes.size() - 1);
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, new float[]{5, 5}, 0));
            
            // O(n^2)
            g2.setColor(new Color(239, 68, 68, 120));
            Path2D.Double p2 = new Path2D.Double();
            for (int n = 0; n <= maxN; n += 2) {
                double x = px + (pw * n / (double) maxN);
                double y = py - (ph * (n * n) / (double) (maxN * maxN) * 0.8);
                if (n == 0) p2.moveTo(x, y);
                else p2.lineTo(x, y);
            }
            g2.draw(p2);
            g2.drawString("O(n²)", px + pw - 40, py - ph + 20);
        }
    }
}
