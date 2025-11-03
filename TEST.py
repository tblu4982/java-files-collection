#!/usr/bin/env python3
import re
import cmath

def parse_quadratic(equation: str):
    """
    Parse input like 'y = x^2 - 2x - 3' or 'y - x^2 = 6x + 5'
    and return coefficients (a, b, c) for ax^2 + bx + c = 0
    """
    # Remove spaces and 'y' since we only care about x
    eq = equation.replace(" ", "").replace("y", "")
    if "=" not in eq:
        raise ValueError("Equation must contain '='")

    left, right = eq.split("=")
    # Move everything to left-hand side
    expr = left + "-(" + right + ")"

    # Expand x^2 terms
    expr = expr.replace(")(", ")*(")  # handle implicit multiplication
    expr = expr.replace("-", "+-")    # unify subtraction

    # Extract coefficients
    a = b = c = 0.0
    terms = re.findall(r'[+-]?\d*x\^2|[+-]?\d*x|[+-]?\d+', expr)
    for t in terms:
        if "x^2" in t:
            coef = t.replace("x^2", "")
            a += float(coef) if coef not in ["", "+", "-"] else float(coef + "1")
        elif "x" in t:
            coef = t.replace("x", "")
            b += float(coef) if coef not in ["", "+", "-"] else float(coef + "1")
        else:
            c += float(t)
    return a, b, c

def solve_quadratic(a, b, c):
    if a == 0:
        if b == 0:
            return "No valid solution" if c != 0 else "Infinitely many solutions"
        return (-c / b,)
    D = b*b - 4*a*c
    sqrtD = cmath.sqrt(D)
    return ((-b + sqrtD)/(2*a), (-b - sqrtD)/(2*a))

if __name__ == "__main__":
    eq = input("Enter quadratic equation (e.g. y = x^2 - 2x - 3): ")
    a, b, c = parse_quadratic(eq)
    roots = solve_quadratic(a, b, c)
    print(f"Equation parsed as: {a}x^2 + {b}x + {c} = 0")
    if isinstance(roots, tuple) and len(roots) == 1:
        print("Linear root:", roots[0])
    else:
        print("x1 =", roots[0])
        print("x2 =", roots[1])
