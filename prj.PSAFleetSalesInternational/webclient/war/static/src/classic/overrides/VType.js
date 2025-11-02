/**
 * //TODO PDA 11.1.2022 Remove after the code will have been moved into lib.Sencha.bc.common and make I18N in BC.i18n context
 *
 *
 * @author petr.darbujan
 * @since 11.01.2022
 */
Ext.define('PSAFS.overrides.VType', {

	override: 'Ext.form.field.VTypes',

	// vtype validation function 'trim' - do not allow leading or trailing space-character(s)
	trim: function(value) {
		return this.trimRe.test(value);
	},
	// RegExp for the value to be tested against within the validation function - it has to start and end with a visible character (space is not allowed
	trimRe: /^\S$|^\S\S$|^\S.*\S$/i,

	// vtype Text property: The error text to display when the validation function
	// returns false
	trimText: 'Not a valid text. It can not start or end with character space.',

	// vtype Mask property: The keystroke filter mask
	trimMask: /[\S ]/i

});
