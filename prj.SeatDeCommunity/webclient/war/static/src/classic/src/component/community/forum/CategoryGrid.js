/**
 * Category grid component.
 *
 * @author jan.milota
 * @since 14.10.2016
 */
Ext.define('SDSC.component.community.forum.CategoryGrid', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.sdscCategoryGrid',

	requires: [
		'BC.data.GridStore',
		'Ext.data.proxy.Memory',
		'SDSC.i18n',
		'SDSC.model.community.forum.ForumCategoryItemModel',
		'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'SDSC.component.community.article.ArticleInfoColumn'
	],

	config: {
		categoryData: undefined
	},

	updateCategoryData: function (data) {

		var me = this,
			cb = function () {
				var store = me.getStore();
				store.loadRawData(data);
			};
		me.isConfiguring
			? me.on({ render: cb, single: true })
			: cb();
	},

	collapsible: true,
	titleCollapse: true,
	border: true,

	header: {
		titlePosition: 2
	},

	store: {
		type: 'bcGridStore',
		proxy: 'memory',
		remoteSort: false,
		model: 'SDSC.model.community.forum.ForumCategoryItemModel'
	},

	columns: function () {

		var mForumCategoryItemOTOModel = SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata,
			getCol = function (cfg) {
				cfg.hideable = false;
				return BC.utils.ClassicGridUtils.getColumnByType(cfg);
			};

		return [
			getCol({
				metadata: mForumCategoryItemOTOModel.forumCategoryName,
				text: SDSC.i18n.text.KEY27,
				disableEncoding: true,
				flex: 1
			}),
			getCol({
				metadata: mForumCategoryItemOTOModel.topicCount,
				text: SDSC.i18n.text.KEY28,
				align: 'center',
				width: 95
			}),
			getCol({
				metadata: mForumCategoryItemOTOModel.articleCount,
				text: SDSC.i18n.text.KEY32,
				align: 'center',
				width: 95
			}),
			{
				xtype: 'sdscArticleInfoColumn',
				dataIndex: mForumCategoryItemOTOModel.lastArticle.name
			}
		];
	}
});
