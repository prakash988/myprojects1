/**
 * Utility for creating component UI names in mandants colors
 *
 * @author adam.dressler
 * @since 22.01.2018
 */
Ext.define('PSAFS.utils.MandantUtils', {
	requires: [
		'PSAFS.EnumMetadata'
	],

	singleton: true,

	constructor: function() {
		this.mandants = {};

		var mandantConstants = PSAFS.EnumMetadata.system.Mandant.constants;
		this.mandants[mandantConstants.PEUGEOT.itemCode.toUpperCase()] = mandantConstants.PEUGEOT.text.toLowerCase();
		this.mandants[mandantConstants.CITROEN.itemCode.toUpperCase()] = mandantConstants.CITROEN.text.toLowerCase();
		this.mandants[mandantConstants.DS.itemCode.toUpperCase()] = mandantConstants.DS.text.toLowerCase();
	},

	/**
	 * @param mandantContext mandant code
	 * @returns {string} mandant name
	 */
	getMandantName: function (mandantContext) {
		var mandantName;

		for (var key in this.mandants) {
			if (mandantContext === key) {
				mandantName = this.mandants[key];
			}
		}

		// if (!mandantName){
		// 	Ext.log(mandantContext + " is not valid mandantContext");
		// }

		return mandantName
	},

	/**
	 * @param {String} prefix - Prefix of component UI
	 * @param {String} mandantContext - mandant code
	 * @returns {string} - UI name for component in color of mandant
	 */
	getMandantUI: function (prefix, mandantContext) {
		// if BC.userContext is not defined then user is not logged in and it's not necessary to check for mandantContext
		if (!mandantContext && BC.userContext){
			// Ext.log('mandantContext is not defined');
			mandantContext = BC.userContext;
		}

		var mandantName = this.getMandantName(mandantContext) || 'neutral';
		return prefix + mandantName
	}
});