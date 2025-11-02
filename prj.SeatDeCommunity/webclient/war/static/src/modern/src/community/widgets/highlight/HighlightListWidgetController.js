/**
 * HighlightList Widget Controller
 *
 * @author petr.darbujan
 * @since 06.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscHighlightListWidgetController',

	onRefresh: function () {

		// set chrome environments to ensure same look in all browsers
		CKEDITOR.env.chrome = true;
		CKEDITOR.env.ie = false;
		CKEDITOR.env.cssClass = "cke_browser_webkit";

		var store = this.getStore('highlightListStore');
		if (store) {
			store.reload();
		}
	},

	onHighlightListResponseData: function (store, data) {
		this.getViewModel().set('highlightCreationBehavior', data.data.highlightCreationPermissionLevel);
	},

	onHighlightListBeforeLoad: function (store, operation) {
		var activeFilterValue = this.getViewModel().get('activeFilterValue');

		operation.getProxy().extraParams['simpleCriteria'] = (activeFilterValue === null)
			? null
			: '{"operator":"AND","criteria":[{"operator":"EQUALS","fieldName":"active","dataType":"boolean","value":' + activeFilterValue + '}]}';
	},

	onHighlightClick: function (grid, row) {
		var vm = this.getViewModel(),
			dialog = this.getView().down('sdscHighlightDialog'),
			selectedHighlight = row.record;

		vm.set('fileName', null);
		vm.set('imageFile', null);
		vm.set('active', false);
		vm.set('highlightData', null);

		if (selectedHighlight) {
			dialog = this.getView().getHighlightDetailDialog();
			dialog.highlightId = selectedHighlight.getId();
			dialog.show();
		}
	},

	onNewHighlightClick: function () {
		var vm = this.getViewModel(),
			dialog = this.getView().getHighlightDetailDialog();

		vm.set('fileName', null);
		vm.set('imageFile', null);
		vm.set('active', false);
		vm.set('highlightData', null);

		dialog.show();
	},

	onActiveFilterChange: function () {
		this.getStore('highlightListStore').reload();
	}
});
