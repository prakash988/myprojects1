/**
 * Ext.form.field.Base override with support of mandant specific styling
 *
 * @author adam.dressler
 * @since 02.07.2018
 */
Ext.define('PSAFS.overrides.Base', {
	override: 'Ext.form.field.Base',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function () {
		this.callParent(arguments);
		this.addCls(this.getMandantUI());
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('psafs-field-', mandantContext);
	}
});