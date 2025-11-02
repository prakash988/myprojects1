/**
 * SlaveTabPanel override with support for separators
 *
 * @author adam.dressler
 * @since 29.05.2018
 */
Ext.define('PSAFS.overrides.SlaveTabPanel', {
	override: 'BC.view.tab.SlaveTabPanel',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.menu.Separator',
		'PSAFS.utils.MandantUtils'
	],

	config: {
		addMenuSeparator: true
	},

	onTabAfterSetMode: function (slaveTab, newMode) {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		for (var mode in BC.utils.BehaviorUtils.modes) {
			this.getTabBar().removeCls('tabBar-peugeot-' + mode);
		}

		if (newMode) {
			this.getTabBar().addCls('tabBar-' + PSAFS.utils.MandantUtils.mandants[mandantContext] + '-' + newMode);
		}

		this.callParent(arguments);
	},

	initComponent: function () {
		this.callParent(arguments);

		if (this.getAddMenuSeparator()) {
			this.on('add', function (me, tabPanel, index) {
				me.suspendEvent('add');
				var separator = me.add(
					{
						xtype: 'menuseparator',
						dontSetActive: true,
						isSeparator: true,
						getTabPermissionLevel: function () {
						},
						tabPermissionName: 'tabPermissionName'
					}
				);
				me.tabItems.splice(index, 0, separator);
				separator.tab && separator.tab.addCls(me.getSeparatorUI());
				me.resumeEvent('add');
			});
		}
	},

	getSeparatorUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		return PSAFS.utils.MandantUtils.getMandantUI('top-separator-', mandantContext);
	}
});