package com.google.common.graph;

import java.util.Set;
@ElementTypesAreNonnullByDefault
interface BaseGraph<N> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    Set<N> adjacentNodes(N node);

    boolean allowsSelfLoops();

    int degree(N node);

    Set<EndpointPair<N>> edges();

    boolean hasEdgeConnecting(EndpointPair<N> endpoints);

    boolean hasEdgeConnecting(N nodeU, N nodeV);

    int inDegree(N node);

    ElementOrder<N> incidentEdgeOrder();

    Set<EndpointPair<N>> incidentEdges(N node);

    boolean isDirected();

    ElementOrder<N> nodeOrder();

    Set<N> nodes();

    int outDegree(N node);

    Set<N> predecessors(N node);

    @Override
    Set<N> successors(N node);

    default Iterable predecessors(Object node) {
        return predecessors((BaseGraph<N>) node);
    }

    @Override
    default Iterable successors(Object node) {
        return successors((BaseGraph<N>) node);
    }
}
