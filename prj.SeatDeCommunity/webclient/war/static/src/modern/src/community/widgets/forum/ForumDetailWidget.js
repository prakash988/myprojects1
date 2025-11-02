/**
 * ForumDetailWidget
 *
 * @author Sreeraj Rajappan
 * @since 17-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumDetailWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscForumDetailWidget',

	requires: [
		'BC.component.DialogWindow',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BC.grid.Grid',
		'BC.i18n',
		'Ext.grid.Grid',
		'Ext.layout.Float',
		'Ext.layout.VBox',
		'SDSC.community.dataview.plugin.PageSizeLoadingPlugin', //already used
		'SDSC.component.CircleIconButton',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumCategoryItemOTOModel',
		'SDSC.utils.gridUtils'
	],

	cls: 'widget-panel bread-scrums-panel',

	controller: 'sdscForumDetailWidgetController',
	viewModel: {
		type: 'sdscForumDetailWidgetViewModel'
	},

	flex: { grow: 1 },
	layout: 'vbox',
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
								html: '<p class="bread-scrums">{forumName}</p>',
								hidden: '{!forumName}'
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
							handler: 'onNewTopic',
							tooltip: SDSC.i18n.text.KEY1,
							iconCls: 'x-far fa-comment-plus',
							bind: {
								permissionLevel: '{forumDetail.forumTopicCreationPermissionLevel}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							tooltip: SDSC.i18n.text.KEY23,
							iconCls: 'x-fas fa-plus base-font-size',
							handler: 'onNewCategory',
							bind: {
								permissionLevel: '{forumDetail.forumCategoryCreationPermissionLevel}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleActivity',
							defaultTooltip: SDSC.i18n.text.FORUM_IS_LOCKED___TAP_TO_UNLOCK,
							pressedTooltip: SDSC.i18n.text.FORUM_IS_OPENED___TAP_TO_LOCK,
							defaultIconCls: 'x-fas fa-lock',
							pressedIconCls: 'x-fas fa-unlock',
							bind: {
								permissionLevel: '{forumDetail.forumActivityTogglingPermissionLevel}',
								pressed: '{forumDetail.active}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleForumVisibility',
							defaultTooltip: SDSC.i18n.text.FORUM_IS_HIDDEN___TAP_TO_GET_VISIBLE,
							pressedTooltip: SDSC.i18n.text.FORUM_IS_VISIBLE___TAP_TO_GET_HIDDEN,
							defaultIconCls: 'x-fas fa-eye-slash',
							pressedIconCls: 'x-fal fa-eye',
							bind: {
								permissionLevel: '{forumDetail.forumVisibilityTogglingPermissionLevel}',
								pressed: '{forumDetail.visible}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onForumDelete',
							tooltip: SDSC.i18n.text.FORUM_DELETE_LOSCHEN,
							iconCls: 'x-fas fa-trash',
							bind: {
								permissionLevel: '{forumDetail.forumDeletionPermissionLevel}',
								pressed: '{forumDetail.visible}'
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
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			ui: 'seasc-grid',
			emptyText: '<span>' + BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT + '</span>',
			sortable: false,
			minHeight: 100,
			width: '100%',
			bind: {
				store: '{categoryListGridStore}',
				selection: '{selectedRecord}'
			},
			listeners: {
				childtap: 'onItemDetail'
			},
			columns: [
				{
					text: SDSC.i18n.text.KEY27,
					dataIndex: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.forumCategoryName.name,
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
					text: SDSC.i18n.text.KEY28,
					dataIndex: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.topicCount.name,
					align: 'center',
					width: 76
				},
				{
					text: SDSC.i18n.text.KEY32,
					dataIndex: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.articleCount.name,
					align: 'center',
					width: 80
				},
				{
					flex: 1,
					hideable: false,
					text: SDSC.i18n.text.KEY19,
					dataIndex: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.lastArticle.name,
					cell: {
						encodeHtml: false
					},
					renderer: 'articleColumnRenderer'
				},
				SDSC.utils.gridUtils.getNavigationCellIcon({
					dataIndex: SDSC.modelGen.community.forum.ForumCategoryItemOTOModel.metadata.lastArticle.name,
					iconClsBindDescriptor: 'x-fal fa-arrow-right base-font-size',
					isPressed: 'false',
					gridEvent: 'childdoubletap'
				})
			]
		}
	],

	getNewCategoryDialog: function () {
		if (!this.newCategoryDialog || this.newCategoryDialog.isDestroyed) {
			this.newCategoryDialog = this.add(this.dialogs[0]);
		}
		return this.newCategoryDialog;
	},

	dialogs: [
		{
			xtype: 'bcDialogWindow',
			title: SDSC.i18n.text.KEY23,
			modal: true,
			width: 340,
			listeners: {
				beforeshow: function (dialog) {
					dialog.down('bcFormPanel').down('bcTextField').setValue(null);
				}
			},

			items: {
				xtype: 'bcFormPanel',
				buttons: [
					{
						xtype: 'button',
						text: BC.i18n.text.common.btn.save.LABEL,
						handler: 'onCategoryCreate',
						ui: 'action round',
						margin: '0 8',
						formBind: true
					},
					{
						xtype: 'button',
						text: BC.i18n.text.common.btn.cancel.LABEL,
						ui: 'action round grey',
						handler: function (button) {
							button.up('bcDialogWindow').destroy();
						}
					}

				],
				items: [
					{
						xtype: 'bcTextField',
						placeholder: SDSC.i18n.text.KEY9,
						labelWidth: 120,
						allowBlank: false
					}
				]
			}
		}
	]
});