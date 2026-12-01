import { useEffect, useRef, useState } from 'react'

/** Animates from the previous value (or 0) up to `target` whenever it changes.
 * Returns null until the first real value arrives, so callers can keep
 * showing a loading placeholder instead of an animated "0". */
export function useCountUp(target, durationMs = 900) {
  const [value, setValue] = useState(null)
  const lastTarget = useRef(0)

  useEffect(() => {
    if (target === null) return undefined

    const from = lastTarget.current
    const start = performance.now()
    let raf

    function tick(now) {
      const progress = Math.min((now - start) / durationMs, 1)
      const eased = 1 - Math.pow(1 - progress, 3)
      setValue(from + (target - from) * eased)
      if (progress < 1) {
        raf = requestAnimationFrame(tick)
      } else {
        lastTarget.current = target
      }
    }

    raf = requestAnimationFrame(tick)
    return () => cancelAnimationFrame(raf)
  }, [target, durationMs])

  return value
}
