package com.esprit.Dependency.tpDependencyInjection;

// BONUS Atelier 5 : bug volontaire (NullPointerException) pour tester la detection par SonarQube
public class BugDemo { public int longueurNom() { String nom = null; return nom.length(); } public boolean memeNom(String a, String b) { return a == b; } public boolean toujoursVrai(int x) { return x == x; } }
