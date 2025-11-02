/**
 * Override of BC.view.tab.TabPanel with implemantation of UI changing based on user or mandant context
 *
 * @author adam.dressler
 * @since 08.01.2018
 */
Ext.define('PSAFS.overrides.TabPanel', {
	override: 'BC.view.tab.TabPanel',

	requires: [
		'BC.utils.CommonUtils',
		'Ext.menu.Separator',
		'PSAFS.utils.MandantUtils'
	],

	header: {
		title: {
			hidden: true
		}
	},

	initComponent: function () {
		var me = this;

		this.callParent(arguments);

		if (this.isXType('bcSlaveTabPanel')) {
			this.addCls('navigation-detail');
		}
		this.setTabUI();

		this.on('add', function (tab, newItem, newItemIndex) {
			this.suspendEvent('add');
			if (PSAFS.MainTabPanel && PSAFS.MainTabPanel.items && !PSAFS.MainTabPanel.items.items.slice(-1)[0].isSeparator && newItem) {
				var separator = PSAFS.MainTabPanel.openTab({ xtype: 'menuseparator', dontSetActive: true, isSeparator: true }, true);
				separator.setDisabled(true);
				separator.tab && separator.tab.addCls(me.getSeparatorUI());
				separator.separatorTabIndex = newItemIndex + 1;
				PSAFS.MainTabPanel.items.items[newItemIndex].separator = separator;
				separator.isSeparator = true;
			}
			this.resumeEvent('add');
		});

		this.on('remove', function (me, removedItem) {
			me.remove(removedItem.separator && removedItem.separator.id);

			var activeIndex = PSAFS.MainTabPanel.items.items.indexOf(PSAFS.MainTabPanel.getActiveTab());

			if (activeIndex === -1){
				PSAFS.MainTabPanel.setActiveTab(PSAFS.MainTabPanel.items.items.length -2);
				this.resumeEvent('remove');
				return
			}

			if (PSAFS.MainTabPanel.getActiveTab() && PSAFS.MainTabPanel.getActiveTab().isSeparator){
				PSAFS.MainTabPanel.setActiveTab(activeIndex -1);
			}

			if (!PSAFS.MainTabPanel.getActiveTab()){
				PSAFS.MainTabPanel.setActiveTab(PSAFS.MainTabPanel.items.items.length -2);
			}

			this.resumeEvent('remove');
		});
	},

	onAdded: function (tab) {
		this.callParent(arguments);

		if (!this.isSeparator) {
			tab.setUI(this.getTabUI());
		}

		if (this.isXType('bcSlaveTabPanel')) {
			this.addCls('navigation-detail');
		}
	},

	setTabUI: function () {
		var tabUI = this.getTabUI();

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			this.setUI(tabUI);
			if (this.getTabBar) {
				this.getTabBar().setUI(tabUI);
				this.getTabBar().items.items.forEach(function (panel) {
					if (!panel.isSeparator) {
						panel.setUI(tabUI);
					}
				});
			}
		}, this);
	},

	getTabUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		return PSAFS.utils.MandantUtils.getMandantUI('navigation-', mandantContext);
	},

	getSeparatorUI: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		return PSAFS.utils.MandantUtils.getMandantUI('top-separator-', mandantContext);
	}
});