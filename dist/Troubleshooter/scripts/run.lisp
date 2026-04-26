;; File: run.lisp
;; Author: Mahreen Rania
;; Co-authors: Delasi Bright-Dokosi, Martin Khlopin, Nima Khodabandelu
;; Date: 2026-04-26
;; Description: Finds troubleshooting steps that match a requested error

(defun find-path (tree target)
  ;; Finds the first matching path for the requested error
  (cond
    ((null tree) nil)
    ((equal tree target) (list target))
    ((listp tree)
     (let ((result
             (some (lambda (subtree)
                     (find-path subtree target))
                   tree)))
       (if result
           (if (equal (car tree) target)
               result
               (cons (car tree) result))
           nil)))
    (t nil))
)

;; Troubleshooting steps grouped by device and error
(defparameter *manual*
  '(ROOT
     (ROUTER
       (NO_INTERNET restart_router check_cable contact_isp)
       (NO_POWER check_adapter replace_power_supply))
     (PRINTER
       (PAPER_JAM open_tray remove_paper restart_printer)
       (NO_PAPER load_paper check_tray)
       (NO_INK replace_cartridge clean_heads))
     (LAPTOP
       (NO_INTERNET restart_wifi check_router)
       (NO_POWER check_charger replace_battery))
   )
)

;; Reading the error from the command line and printing the matching steps
;; intern + string-upcase converts argv text into the symbol format used in *manual*
(let* ((error (intern (string-upcase (nth 1 *posix-argv*))))
       (path (find-path *manual* error)))
  (dolist (step path)
    (format t "~a~%" step)))