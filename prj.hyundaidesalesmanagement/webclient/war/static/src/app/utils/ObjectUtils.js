/**
 * General Object utils
 *
 * @author juraj.mosko
 * @since 20.02.2019
 */
Ext.define('HDSM.utils.ObjectUtils', {
	singleton: true,

	/**
	 * Deeply clones object.
	 * @param {Object} srcObject
	 * @returns {Object}
	 */
	cloneDeep: function (srcObject) {
		const output = Array.isArray(srcObject) ? [] : {};
		for (const key in srcObject) {
			if (srcObject.hasOwnProperty(key)) {
				const v = srcObject[key];
				output[key] = (typeof v === "object" && v !== null) ? this.cloneDeep(v) : v;
			}
		}
		return output;
	}
});