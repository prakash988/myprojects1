/**
 * override of BC.view.panel.Tab with implemantation of UI changing based on user or mandant context
 *
 * @author adam.dressler
 * @since 08.01.2018
 */
Ext.define('PSAFS.overrides.Tab', {
	override: 'BC.view.panel.Tab',

	requires: [
		'PSAFS.component.Button',
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function () {
		this.callParent(arguments);
		var dockedItems = this.getDockedItems(),
			toolBarUI = this.getToolBarUI();

		this.addCls(this.getMainTabCls());
		this.addCls('psafs-mainTab');

		dockedItems.forEach(function (item) {
			item.addCls(toolBarUI)
		});
	},

	onShow: function () {
		this.callParent(arguments);
		var tabUi = this.getTabUI();
		this.up().getTabBar().setUI(tabUi);

		if (!this.isSeparator){
			this.tab.setUI(tabUi);
		}
	},

	config: {
		defaultButtons: [
			PSAFS.component.Button.createButtonRefresh({ handler: 'onRefreshButtonClick'}),
			PSAFS.component.Button.createButtonClose({ handler: 'onClose'})
		]
	},

	getTabUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext,
			tabUI = PSAFS.utils.MandantUtils.getMandantUI('navigation-', mandantContext);

		if (mandantContext && mandantContext !== BC.userContext) {
			tabUI = tabUI + '-for-' + PSAFS.utils.MandantUtils.mandants[BC.userContext]
		}

		return tabUI
	},

	getToolBarUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext,
			tabUI = PSAFS.utils.MandantUtils.getMandantUI('tab-bar-', mandantContext);

		return tabUI
	},

	getMainTabCls: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext,
			cls = PSAFS.utils.MandantUtils.getMandantUI('mainTab-', mandantContext);

		return cls
	},

	getMandantContext: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		return mandantContext || BC.userContext;
	}
});