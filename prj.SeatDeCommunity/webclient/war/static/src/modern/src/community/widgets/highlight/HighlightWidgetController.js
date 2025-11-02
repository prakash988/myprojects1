/**
 *
 * @author adam.dressler
 * @since 07.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscHighlightWidgetController',

	requires: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		var vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'highlight/getHighlight.json',
				tContext: vm.get('tContext'),
				params: {
					highlightId: this.getView().getWidgetContextData().highlightId
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('highlightData', result.data);
				}
			})
			.done();
	},

	onLinkBtnClick: function () {
		var vm = this.getViewModel && this.getViewModel() || this.lookupViewModel(),
			linkUrl = vm.get('highlightData.linkUrl');

		if (vm.get('highlightData.internalLink')) {
			window.location.href = linkUrl
		} else {
			window.open(linkUrl, '_blank')
		}
	}
});