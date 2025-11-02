/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.05.2018
 */
Ext.define('PSAFS.overrides.SlaveTab', {
	override: 'BC.view.panel.SlaveTab',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function () {
		var mandantUI = this.getMandantUI();

		// this.addCls(this.getSlaveTabCls());

		if (this.tbar){
			this.tbar.cls = mandantUI;
			this.addCls(this.getSlaveTabCls()+'-with-tbar');
		}

		this.callParent(arguments);

		this.getDockedItems().forEach(function (bar) {
			bar.addCls(mandantUI);
			bar.items && bar.items.items.forEach(function (subBar) {
				if (!subBar.isXType('button')){
					subBar.addCls(mandantUI);
				}
			});
		})
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('tab-bar-', mandantContext);
	},

	getSlaveTabCls: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('slave-tab-', mandantContext);
	}
});