/**
 * FavouriteForumTopicList
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.widgets.forum.FavouriteForumTopicListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscFavouriteForumTopicListWidget',

	requires: [
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'Ext.dataview.Component',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.view.component.ImageBox'
	],

	controller: /*  */ 'sdscFavouriteForumTopicListWidgetController',
	viewModel: { type: 'sdscFavouriteForumTopicListWidgetViewModel' },

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.FAVOURITE_FORUM_TOPIC_LIST.name,

	title: SDSC.i18n.text.DEINE_FOREN,

	padding: 10,
	layout: {
		type: 'vbox'
	},
	listeners: {
		refresh: function () {
			this.getViewModel().getStore('favouriteForumTopicStore').reload();
			// this.down('componentdataview').getStore().reload();
		}
	},
	items: [
		{
			xtype: 'componentdataview',
			plugins: {
				sdscListPaging: true
			},
			listeners: {
				select: 'onForumTopicItemSelect'
			},
			bind: {
				store: '{favouriteForumTopicStore}'
			},
			itemConfig: {
				layout: 'hbox',
				viewModel: true,
				cls: 'cursor-pointer',
				padding: 10,
				listeners: {
					painted: function () {
						var vm = this.getViewModel(),
							createdAt = vm.get('record.lastArticle.createdAt'),
							changedAt = vm.get('record.lastArticle.changedAt'),
							articleChangeDateWithoutSeconds = BC.utils.DateUtils.formatDate(changedAt || createdAt, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds);

						vm.set('articleChangeDateWithoutSeconds', articleChangeDateWithoutSeconds + ' ' + SDSC.i18n.text.UHR);
					}
				},
				items: [
					{
						xtype: 'sdscImageBox',
						imageSize: 42,
						bind: {
							imageId: '{record.lastArticle.author.memberImageId}'
						}
					},
					{
						xtype: 'component',
						reference: 'contentBox',
						margin: '0 0 0 15',
						bind: {
							html: '<span style="color:gray; font-weight: 300">{record.forumTopicName}</span></span><br/>{articleChangeDateWithoutSeconds}'
						}
					}
				]
			}
		}
	]

});
