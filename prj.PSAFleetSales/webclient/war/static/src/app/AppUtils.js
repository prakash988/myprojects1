/**
 * PSAFS AppUtils
 *
 * @author petr.darbujan
 * @since 21.03.2018
 */
Ext.define('PSAFS.AppUtils', {
	singleton: true,

	/**
	 * Returns mandant specifics locale
	 * @param {string} mandantContext typically single character
	 */
	mandantLocale: function(mandantContext){
		var locale = BC.Locale;
		if (BC.Locale.variant !== mandantContext){
			locale = Ext.clone(BC.Locale);
			locale.variant = mandantContext;
		}
		return locale;
	}
});