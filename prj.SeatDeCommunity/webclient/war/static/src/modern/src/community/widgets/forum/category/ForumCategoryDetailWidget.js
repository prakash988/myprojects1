/**
 * ForumCategoryWidget
 *
 * @author Sreeraj Rajappan
 * @since 19-12-2018
 */
Ext.define('SDSC.community.widgets.forum.category.ForumCategoryDetailWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscForumCategoryDetailWidget',

	requires: [
		'BC.grid.Grid',
		'BC.i18n',
		'Ext.grid.Grid',
		'Ext.layout.Float',
		'Ext.layout.VBox',
		'SDSC.community.dataview.plugin.PageSizeLoadingPlugin',
		'SDSC.component.CircleIconButton',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumTopicItemOTOModel',
		'SDSC.utils.gridUtils'
	],

	cls: 'widget-panel bread-scrums-panel',

	uses: [
		'SDSC.view.community.common.ArticleDialog'
	],

	controller: 'sdscForumCategoryDetailWidgetController',
	viewModel: {
		type: 'sdscForumCategoryDetailWidgetViewModel'
	},

	flex: { grow: 1 },
	layout: 'vbox',

	lazyItems: [
		{
			xtype: 'sdscArticleDialog',
			lazyConfigName: 'articleDlg'
		}
	],

	padding: '0 0 18 0',
	listeners: {
		onWidgetInit: 'onWidgetInit'
	},
	items: [
		{
			xtype: 'container',
			cls: 'bread-scrums-container',
			padding: '0 0 0 18',
			layout: 'float',
			items: [
				{
					xtype: 'container',
					layout: 'float',
					items: [
						{
							bind: {
								html: '{forumLink}',
								hidden: '{!forumLink}'
							}
						},
						{
							bind: {
								html: '{forumItemLink}',
								hidden: '{!forumItemLink}'
							}
						},
						{
							bind: {
								html: '<p class="bread-scrums">{forumCategoryName}</p>',
								hidden: '{!forumCategoryName}'
							}
						}
					]
				},
				{
					xtype: 'container',
					cls: 'float-right-container',
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onArticleDialog',
							iconCls: 'base-font-size x-fas fa-plus',
							bind: {
								permissionLevel: '{categoryDetail.forumTopicCreationPermissionLevel}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleCategoryPin',
							defaultTooltip: SDSC.i18n.text.CATEGORY_IS_UNPINNED___TAP_TO_PIN,
							pressedTooltip: SDSC.i18n.text.CATEGORY_IS_PINNED___TAP_TO_UNPIN,
							iconCls: 'base-font-size',
							defaultIconCls: 'x-fal  fa-thumbtack',
							pressedIconCls: 'x-fas fa-thumbtack',
							bind: {
								permissionLevel: '{categoryDetail.forumCategoryPinTogglingPermissionLevel}',
								pressed: '{categoryDetail.pinned}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleCategoryActivity',
							defaultTooltip: SDSC.i18n.text.CATEGORY_IS_CLOSED___TAP_TO_OPEN,
							pressedTooltip: SDSC.i18n.text.CATEGORY_IS_OPENED___TAP_TO_CLOSE,
							iconCls: 'base-font-size',
							defaultIconCls: 'x-fas fa-lock',
							pressedIconCls: 'x-fas fa-unlock',
							bind: {
								permissionLevel: '{categoryDetail.forumCategoryActivityTogglingPermissionLevel}',
								pressed: '{categoryDetail.active}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleCategoryVisibility',
							defaultTooltip: SDSC.i18n.text.CATEGORY_IS_HIDDEN___TAP_TO_SHOW,
							pressedTooltip: SDSC.i18n.text.CATEGORY_IS_VISIBLE___TAP_TO_HIDE,
							iconCls: 'base-font-size',
							defaultIconCls: 'x-fas fa-eye-slash',
							pressedIconCls: 'x-fal fa-eye',
							bind: {
								permissionLevel: '{categoryDetail.forumCategoryVisibilityTogglingPermissionLevel}',
								pressed: '{categoryDetail.visible}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onCategoryDelete',
							defaultTooltip: SDSC.i18n.text.CATEGORY_DELETE_LOSCHEN,
							iconCls: 'base-font-size x-fas fa-trash',
							bind: {
								permissionLevel: '{categoryDetail.forumCategoryDeletionPermissionLevel}',
								pressed: '{categoryDetail.visible}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			ui: 'seasc-grid',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			emptyText: '<span>' + BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT + '</span>',
			sortable: false,
			minHeight: 100,
			width: '100%',
			bind: {
				store: '{forumCategoryGridStore}',
				selection: '{selectedRecord}'
			},
			itemConfig: {
				viewModel: true  // enable record binding
			},
			listeners: {
				childtap: 'onItemDetail',
				favouriteToggle: 'onFavouriteToggle',
				notificationToggle: 'onNotificationToggle'
			},
			columns: [
				{
					text: SDSC.i18n.text.KEY11,
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.forumTopicName.name,
					minWidth: 100,
					flex: 1,
					cell: {
						encodeHtml: false
					},
					renderer: function (value, row) {
						if (row.get('pinned')) {
							return "<span style='font-size: 15px;padding-right: 15px'> <i class='x-far fa-thumbtack'></i> </span>" + value
						}

						return "<span style='padding-right: 29px'></span>" + value;
					}
				},
				{
					text: SDSC.i18n.text.KEY,
					align: 'center',
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.articleCount.name,
					width: 95
				},
				{
					text: SDSC.i18n.text.KEY12,
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.visitCount.name,
					align: 'center',
					width: 95
				},
				{
					flex: 1,
					minWidth: 350,
					sortable: false,
					hideable: false,
					text: SDSC.i18n.text.KEY19,
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.lastArticle.name,
					cell: {
						encodeHtml: false
					},
					renderer: 'articleColumnRenderer'
				},
				SDSC.utils.gridUtils.getNavigationCellIcon({
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.notified.name,
					iconClsBindDescriptor: 'base-font-size {record.notified ? "x-fas fa-envelope pressed" : "x-fal fa-envelope"}',
					isPressed: 'record.notified',
					gridEvent: 'notificationToggle'
				}),
				SDSC.utils.gridUtils.getNavigationCellIcon({
					dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.favourite.name,
					iconClsBindDescriptor: 'base-font-size {record.favourite ? "x-fas fa-heart pressed" : "x-fal fa-heart"}',
					isPressed: 'record.favourite',
					gridEvent: 'favouriteToggle'
				}),
				SDSC.utils.gridUtils.getNavigationCellIcon({
					// dataIndex: SDSC.modelGen.community.forum.ForumTopicItemOTOModel.metadata.favourite.name,
					iconClsBindDescriptor: 'x-fal fa-arrow-right base-font-size',
					isPressed: 'false',
					cell: {
						tools: {
							play: {
								handler: function (grid, context) {
									var r = context.record;
									grid.lookupController().onItemDetail(grid, r);
								}
							}
						}
					}
				})
			]
		}
	]
});
