/**
 * Vb Monitor detail body controller
 *
 * @author  solan
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailBodyController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmVbMonitorDetailBodyController',

	requires: [
		'BC.utils.RequestUtils'
	],

	uses: [
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTab'
	],

	onRefresh: function () {
		const me = this;
		const vm = this.getViewModel();
		const view = this.getView();
		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'vbMonitor/readViewData.json',
				tContext: vm.get('tContext'),
				params: {
					/* LPTASK solan 10-Apr-19 15:51 jahr ?  */
					idHaendler: vm.get('idHaendler'),
					jahr: vm.get('jahr')
				}
			})
			.then(function (result) {
				/** @type {HDSM.vbmonitor.VbMonitorOTO} */
				const data = result.data;
				if (result.success && data) {
					if (data.rowIndexToSelect) {
						vm.set('einstufungData', data);
						me.manageSlaveTabs();
						vm.notify();
					} else {
						vm.set('vbMonitorDataMessage', data);
					}
				}
				view.setLoading(false);
			})
			.done();
	},

	manageSlaveTabs: function () {
		const view = this.getView();
		const slaveTabPanel = view.lookupReference('vbMonitorSlaveTabs');
		slaveTabPanel.add({
				xtype: 'hdsmVbMonitorIhreEinstufungSubTab',
			}
		);
		slaveTabPanel.setActiveTab(0);
	}
});