/**
 * Override of Ext.window.Window with implemantation of UI changing based on user or mandant context
 *
 * @author adam.dressler
 * @since 22.11.2017
 */
Ext.define('PSAFS.overrides.Window', {
	override: 'Ext.window.Window',

	config: {
		useDefaultPadding: false
	},

	initComponent: function () {
		this.callParent(arguments);
		if (this.getUseDefaultPadding()){
			this.addCls('window-default-padding');
		}
		this.addCls('window-default-ui-psa');
	}
});