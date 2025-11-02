/**
 * Override of BC.view.tab.TabPanel with implementation of UI changing based on benutzer or mandant context
 *
 * @author adam.dressler
 * @since 08.01.2018
 */
Ext.define('HDSM.overrides.TabPanel', {
	override: 'BC.view.tab.TabPanel',

	requires: [
		'BC.utils.CommonUtils',
		'Ext.menu.Separator'
	],

	header: {
		title: {
			hidden: true
		}
	},

	initComponent: function () {
		const me = this;

		this.callParent(arguments);

		if (this.isXType('bcSlaveTabPanel')) {
			this.addCls('navigation-detail');
		}
		this.setTabUI();

		this.on('add', function (tab, newItem, newItemIndex) {
			this.suspendEvent('add');
			if (HDSM.MainTabPanel && HDSM.MainTabPanel.items && !HDSM.MainTabPanel.items.items.slice(-1)[0].isSeparator && newItem) {
				const separator = HDSM.MainTabPanel.openTab({ xtype: 'menuseparator', dontSetActive: true, isSeparator: true }, true);
				separator.setDisabled(true);
				separator.tab && separator.tab.addCls(me.getSeparatorUI());
				separator.separatorTabIndex = newItemIndex + 1;
				HDSM.MainTabPanel.items.items[newItemIndex].separator = separator;
				separator.isSeparator = true;
			}
			this.resumeEvent('add');
		});

		this.on('remove', function (me, removedItem) {
			me.remove(removedItem.separator && removedItem.separator.id);

			const activeIndex = HDSM.MainTabPanel.items.items.indexOf(HDSM.MainTabPanel.getActiveTab());

			if (activeIndex === -1){
				HDSM.MainTabPanel.setActiveTab(HDSM.MainTabPanel.items.items.length -2);
				this.resumeEvent('remove');
				return
			}

			if (HDSM.MainTabPanel.getActiveTab() && HDSM.MainTabPanel.getActiveTab().isSeparator){
				HDSM.MainTabPanel.setActiveTab(activeIndex -1);
			}

			if (!HDSM.MainTabPanel.getActiveTab()){
				HDSM.MainTabPanel.setActiveTab(HDSM.MainTabPanel.items.items.length -2);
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
		const tabUI = this.getTabUI();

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
		return 'navigation-hyundai';
	},

	getSeparatorUI: function () {
		return 'top-separator';
	}
});