/**
 * Radio override, adding css class
 *
 * @author adam.dressler
 * @since 24.05.2018
 */
Ext.define('PSAFS.overrides.Radio', {
	override: 'Ext.form.field.Checkbox',

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		if (this.getHighlight()) {
			this.addCls('radio-button-psa');
		}
	}
});