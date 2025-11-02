/**
 * Topic grid component.
 *
 * @author jan.milota
 * @since 18.10.2016
 */
Ext.define('SDSC.component.community.forum.TopicGrid', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.sdscTopicGrid',

	requires: [
		'BC.data.GridStore',
		'Ext.data.proxy.Memory',
		'SDSC.i18n',
		'SDSC.model.community.forum.ForumTopicItemModel',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'SDSC.component.community.article.ArticleInfoColumn'
	],

	config: {
		topicData: undefined
	},

	updateTopicData: function (data) {

		var me = this,
			cb = function () {
				var store = me.getStore();
				store.loadRawData(data);
			};
		me.isConfiguring
			? me.on({ render: cb, single: true })
			: cb();
	},

	initComponent: function () {
		this.callParent(arguments);
		this.relayEvents(this.view, ['favouriteToggle', 'notificationToggle']);
	},

	border: true,

	listeners: {
		cellclick: function (me, td, cellIndex, record, tr, rowIndex, e) {
			var mForumTopicItemOTOModel = SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata;
			if (e.position.column.dataIndex === mForumTopicItemOTOModel.favourite.name) {
				me.fireEvent('favouriteToggle', me, record);
			}
			else if (e.position.column.dataIndex === mForumTopicItemOTOModel.notified.name) {
				me.fireEvent('notificationToggle', me, record);
			}
		}
	},

	store: {
		type: 'bcGridStore',
		proxy: 'memory',
		remoteSort: false,
		model: 'SDSC.model.community.forum.ForumTopicItemModel'
	},

	columns: function () {

		var mForumTopicItemOTOModel = SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata,
			getCol = function (cfg) {
				cfg.hideable = false;
				return BC.utils.ClassicGridUtils.getColumnByType(cfg);
			},
			pinnedRenderer = function (value, cell, record) {
				return record.get(SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.pinned.name)
					? '<b style="font-weight: bold;">' + value + '</b>'
					: value;
			};

		return [
			getCol({
				metadata: mForumTopicItemOTOModel.forumTopicName,
				text: SDSC.i18n.text.KEY11,
				disableEncoding: true,
				flex: 1,
				renderer: function(value, cell, record){
					return record.get(SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.pinned.name)
						? '<i class="fa fa-paperclip fa-size-16px"></i>&nbsp;&nbsp;<b style="font-weight: bold;">' + value + '</b>'
						: value;
				}
			}),
			getCol({
				metadata: mForumTopicItemOTOModel.articleCount,
				text: SDSC.i18n.text.KEY,
				align: 'center',
				width: 105,
				renderer: pinnedRenderer
			}),
			getCol({
				metadata: mForumTopicItemOTOModel.visitCount,
				text: SDSC.i18n.text.KEY12,
				align: 'center',
				width: 95,
				renderer: pinnedRenderer
			}),
			{
				xtype: 'sdscArticleInfoColumn',
				dataIndex: mForumTopicItemOTOModel.lastArticle.name
			},
			getCol({
				metadata: mForumTopicItemOTOModel.notified,
				width: 40,
				sortable: false,
				trueCls: 'fa fa-envelope fa-color-base fa-size-16px bc-cursor-pointer',
				falseCls: 'fa fa-envelope-o fa-color-base fa-size-16px bc-cursor-pointer'
			}),
			getCol({
				metadata: mForumTopicItemOTOModel.favourite,
				width: 40,
				sortable: false,
				trueCls: 'fa fa-star fa-color-base fa-size-16px bc-cursor-pointer',
				falseCls: 'fa fa-star-o fa-color-base fa-size-16px bc-cursor-pointer'
			})
		];
	}
});
