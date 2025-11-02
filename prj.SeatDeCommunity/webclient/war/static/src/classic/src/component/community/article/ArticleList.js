/**
 * Article grid component.
 *
 * @author jan.milota
 * @since 15.11.2016
 */
Ext.define('SDSC.component.community.article.ArticleList', {
	extend: 'SDSC.component.common.AbstractListWidget',
	alias: 'widget.sdscArticleList',

	requires: [
		'SDSC.view.community.article.ArticleDetail'
	],


	/**
	 *
	 * @param {SDSC.model.community.article.ArticleItemModel} record
	 * @returns {SDSC.view.community.article.ArticleDetail} articleDetail component
	 */
	getRecordComponent: function (record) {
		var itemsCount = this.items ? this.items.getRange().length : 0,
			style = { backgroundColor: itemsCount % 2 === 0 ? '#fff' : '#eee' },
			r;

		r = Ext.create({
			xtype: 'sdscArticleDetail',
			articleData: record,
			padding: 10,
			style: style
		});
		this.relayEvents(r, ['quote']);

		return r;
	},

	getItemById: function (id) {
		return this.items.findBy(function (item) {
			return id === item.getArticleData().getId();
		});
	}
});