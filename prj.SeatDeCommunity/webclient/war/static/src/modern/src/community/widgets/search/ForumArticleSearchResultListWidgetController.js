/**
 * ForumArticleSearchResultList Widget Controller
 *
 * @author petr.darbujan
 * @since 16.01.2019
 */
Ext.define('SDSC.community.widgets.search.ForumArticleSearchResultListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscForumArticleSearchResultListWidgetController',

	onRefresh: function () {
		var vm = this.getViewModel(),
			store = this.getStore('searchResultStore');

		if (!store) {
			vm.notify();
			store = this.getStore('searchResultStore');
		}
		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {Ext.Component} sender
	 * @param {Object} newData
	 */
	onAuthorUpdateData: function (sender, newData) {
		sender.setHtml(newData ? newData.title : '');
	}
});