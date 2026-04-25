(defun find-path (tree target)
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

(let* ((error (intern (string-upcase (nth 1 *posix-argv*))))
       (path (find-path *manual* error)))
  (dolist (step path)
    (format t "~a~%" step)))