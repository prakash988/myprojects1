/**
 * NewPrizeList Widget Controller
 *
 * @author vladislav.kostka
 * @since 14. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.NewPrizeListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscNewPrizeListWidgetController',

	onRefresh: function () {
		var vm = this.getViewModel(),
			store = this.getStore('newPrizeListStore');

		if (!store) {
			vm.notify();
			store = this.getStore('newPrizeListStore');
		}
		if (store) {
			store.reload();
		}
	},

	onNewPrizeBrowseViewResponseData: function (store, result) {
		var vm = this.getViewModel();
		/**
		 * @type {	SDSC.prize.NewPrizeBrowseViewOTO} data
		 */
		var data = result.data;
		if (result.success && data) {
			vm.set('newPrizeListExportPermissionLevel', data.newPrizeListExportPermissionLevel);
			vm.set('prizeAcceptanceDecidingPermissionLevel', data.prizeAcceptanceDecidingPermissionLevel);
			vm.set('year', data.selectedYear);
		}
	},

	onExecuteFilter: function (cmp, newValue) {
		var vm = this.getViewModel();
		if (vm && newValue) {
			vm.set('year', newValue);
			vm.notify();
			this.onRefresh();
		}
	},

	onEdit: function (grid, info) {
		var me = this,
			prizeId = info.record.get('prizeId'),
			dialog = me.getView().getPrizeAcceptanceDialog();
		dialog.prizeId = prizeId;
		dialog.show();
	},

	onPrizeAcceptanceSave: function () {
		var view = this.getView();
		var parent = view.up('sdscAbstractView');
		if (view && parent) {
			parent.viewRefreshFn();
		}
	}
});