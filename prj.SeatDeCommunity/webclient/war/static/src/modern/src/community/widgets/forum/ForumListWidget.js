/**
 * ForumList
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2018
 */
Ext.define('SDSC.community.widgets.forum.ForumListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscForumListWidget',

	requires: [
		'BC.component.DialogWindow',
		'BC.field.DisplayField',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BC.i18n',
		'Ext.dataview.Component',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.community.dataview.plugin.ListPaging', //already used
		'SDSC.component.CircleIconButton',
		'SDSC.i18n'
	],

	controller: 'sdscForumListController',
	viewModel: {
		type: 'sdscForumListViewModel'
	},

	title: SDSC.i18n.text.FOREN,

	cls: 'widget-panel bread-scrums-panel',
	// flex: { grow: 1 },
	layout: 'vbox',
	padding: '0 10 10 10',
	listeners: {
		refresh: 'onRefresh'
	},
	tools: [
		{
			type: 'comment-plus',
			handler: 'onNewTopic',
			tooltip: SDSC.i18n.text.KEY1,
			bind: {
				permissionLevel: '{forumTopicCreationPermissionLevel}'
			}
		},
		{
			type: 'plus',
			handler: 'onNewForum',
			bind: {
				permissionLevel: '{forumCreationPermissionLevel}'
			}
		}
	],
	items: [
		{
			xtype: 'componentdataview',
			layout: 'vbox',
			plugins: {
				sdscListPaging: true
			},
			bind: {
				store: '{forumListStore}'
			},
			itemConfig: {
				layout: 'hbox',
				viewModel: true,
				padding: 10,
				items: [
					{
						xtype: 'container',
						layout: 'vbox',
						width: "100%",
						items: [
							{
								xtype: 'container',
								layout: 'hbox',
								defaults: {
									listeners: {
										painted: function () {
											var me = this;
											if (!me.isXType('button')) {
												this.el.dom.onclick = function () {
													me.lookupController().onForumDetail(me);
												}
											}
										}
									}
								},
								items: [
									{
										xtype: 'component',
										cls: 'circular list-icon-container icon-bg',
										height: 42,
										hidden: true,
										bind: {
											hidden: '{!record.active}',
											html: '<i class="x-fas fa-unlock"></i>'
										}
									},
									{
										xtype: 'component',
										cls: 'circular list-icon-container icon-bg',
										height: 42,
										hidden: true,
										bind: {
											hidden: '{record.active}',
											html: '<i class="x-fas fa-lock"></i>'
										}
									},
									{
										xtype: 'component',
										margin: '0 0 0 15',
										flex: { grow: 1, shrink: 1 },
										bind: {
											html: '<p style="font-size: 13px; padding-left:15px;font-weight: 400; color: grey;">{record.forumName}</p>'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onToggleActivity',
										defaultTooltip: SDSC.i18n.text.FORUM_IS_LOCKED___TAP_TO_UNLOCK,
										pressedTooltip: SDSC.i18n.text.FORUM_IS_OPENED___TAP_TO_LOCK,
										iconCls: 'base-font-size',
										defaultIconCls: 'x-fas fa-lock',
										pressedIconCls: 'x-fas fa-unlock',
										bind: {
											permissionLevel: '{record.forumActivityTogglingPermissionLevel}',
											pressed: '{record.active}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onToggleForumVisibility',
										defaultTooltip: SDSC.i18n.text.FORUM_IS_HIDDEN___TAP_TO_GET_VISIBLE,
										pressedTooltip: SDSC.i18n.text.FORUM_IS_VISIBLE___TAP_TO_GET_HIDDEN,
										iconCls: 'base-font-size',
										defaultIconCls: 'x-fas fa-eye-slash',
										pressedIconCls: 'x-fal fa-eye',
										bind: {
											permissionLevel: '{record.forumVisibilityTogglingPermissionLevel}',
											pressed: '{record.visible}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onForumDelete',
										tooltip: SDSC.i18n.text.FORUM_DELETE_LOSCHEN,
										iconCls: 'base-font-size x-fas fa-trash',
										bind: {
											permissionLevel: '{record.forumDeletionPermissionLevel}',
											pressed: '{record.visible}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onForumDetail'
									}
								]
							},
							{
								xtype: 'component',
								margin: '0 0 0 48',
								bind:
									{
										data: '{record.forumCategoryList}'
									},
								tpl: new Ext.XTemplate(
									'<tpl for=".">',
									'<tpl if="this.isTwoColumns()">',
									'<div style="width:50%;display:inline-table;">',
									'<tpl else>',
									'<div style="width:100%;display:inline-table;">',
									'</tpl>',
									'<div class="forum-category-item" forumCategoryId="{forumCategoryId}" style="border-top:1px solid #eff2f0;margin-left: 16px; ">',
									'<div style="float:right;">',
									'<span class="  x-fal fa-arrow-right" ' +
									'style="padding-top:8px;padding-left:8px;float:left;font-size:18px;border:1px solid #eff2f0;border-radius:34px;width:34px;height:34px;cursor:pointer;margin-top:4px;">',
									'</div>',
									'<div style="margin:auto"><p style="padding-left:8px;">{forumCategoryName}</p></div>',
									'</div>',
									'</div>',
									'</tpl>',
									{
										isTwoColumns: function () {
											return (window.innerWidth || document.body.clientWidth) >= 1200;
										}
									}
								),
								itemSelector: 'div.forum-category-item',
								listeners: {
									click: {
										element: 'element',
										delegate: 'div.forum-category-item',
										fn: 'onCategoryClick'
									}

								}
							}
						]
					}
				]
			}
		}
	],
	/**
	 * @private
	 */
	newForumDialog: null,

	getNewForumDialog: function () {
		if (!this.newForumDialog) {
			this.newForumDialog = this.add(this.lazyItems[0]);
		}
		return this.newForumDialog;
	},
	lazyItems: [
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'newForumDialog',
			title: SDSC.i18n.text.KEY18,
			modal: true,
			resetOnShow: true,
			width: 280,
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
						handler: 'onForumCreate',
						ui: 'action round',
						margin: '0 8',
						formBind: true
					},
					{
						xtype: 'button',
						text: BC.i18n.text.common.btn.cancel.LABEL,
						ui: 'action round grey',
						handler: function (button) {
							button.up('bcDialogWindow').hide();
						}
					}
				],
				items: [
					{
						xtype: 'bcTextField',
						placeholder: SDSC.i18n.text.KEY21,
						margin: '10 0',
						labelWidth: 120,
						required: true
					}
				]
			}
		}
	]
})
;