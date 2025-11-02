/**
 * Ext.form.field.Base override with support of mandant specific styling
 *
 * @author adam.dressler
 * @since 02.07.2018
 */
Ext.define('PSAFS.overrides.Base', {
	override: 'Ext.form.field.Base',

	initComponent: function () {
		this.callParent(arguments);
		this.addCls('psafs-field-psa');
	}
});