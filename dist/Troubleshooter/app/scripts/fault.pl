% File: fault.pl
% Authors: Mahreen Rania, Delasi Bright-Dokosi, Martin Khlopin, Nima Khodabandelu
% Date: 2026-04-26
% Description: Maps detected errors to the most likely root cause


% CHECKS (facts)

% Router checks
check(router_restart, failed).
check(cable, okay).
check(outlet, okay).

status(internet, down).
status(led, off).

% Printer checks
check(paper_tray, empty).
check(cartridge, empty).
check(jam_sensor, triggered).

% Laptop checks
check(charger, connected).
check(battery, dead).
check(wifi_adapter, off).

status(power, off).


% ROUTER WHY LOGIC

cause(no_internet, router_issue) :-
    check(router_restart, failed),
    status(internet, down).

cause(no_internet, cable_issue) :-
    check(cable, faulty).

cause(no_power, power_supply_issue) :-
    check(cable, okay),
    check(outlet, okay),
    status(led, off).


% PRINTER WHY LOGIC

cause(paper_jam, mechanical_issue) :-
    check(jam_sensor, triggered).

cause(no_paper, empty_tray) :-
    check(paper_tray, empty).

cause(no_ink, cartridge_empty) :-
    check(cartridge, empty).


% LAPTOP WHY LOGIC
cause(no_power, battery_failure) :-
    check(charger, connected),
    check(battery, dead),
    status(power, off).

cause(no_internet, wifi_disabled) :-
    check(wifi_adapter, off).


% DEFAULT (BACKTRACK FALLBACK)
% If no earlier rule matches, return unknown instead of failing the query
cause(_, unknown).
