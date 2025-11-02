/**
 * Forum view.
 *
 * @author jan.milota
 * @since 03.10.2016
 */
Ext.define('SDSC.view.community.forum.Forum', {
	extend: 'Ext.Container',
	alias: 'widget.sdscForum',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.ComboBox',
		'BC.component.form.TextField',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.component.common.Widget',
		'SDSC.component.community.forum.CategoryGrid',
		'SDSC.component.community.forum.ForumBreadcrumbs',
		'SDSC.component.community.forum.TopicGrid',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumInfoOTOModel',
		'SDSC.modelGen.community.forum.ForumViewOTOModel',
		'SDSC.view.community.forum.ForumController',
		'SDSC.view.community.forum.ForumViewModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.component.DialogWindow',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'Ext.grid.plugin.DragDrop',
		'SDSC.modelGen.community.forum.ForumItemOTOModel'
	],

	controller: 'sdscForumController',
	viewModel: { type: 'sdscForumViewModel' },

	isTab: true,   // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onRefresh'
	},

	config: {
		forumList: undefined
	},
	bind: {
		forumList: '{forumData.' + SDSC.modelGen.community.forum.ForumViewOTOModel.metadata.forumList.name + '}'
	},

	/**
	 * @param {SDSC.community.forum.ForumItemOTO[]} data
	 */
	updateForumList: function (data) {

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

			var c = this.lookupController(),
				container = this.lookupReference('categoryContainer'),
				forumId = this.getViewModel().get('forumId'),
				enabledPlName = BC.EnumMetadata.permissionLevel.constants.ENABLED.name,
				lockMenu = [], visibilityMenu = [], deleteMenu = [],
				cmp, title,
				/** @type SDSC.community.forum.ForumItemOTO */
				item;

			container.removeAll();

			for (var i = 0, len = data.length; i < len; i++) {

				item = data[i];
				title = '';

				if (!item.active) {
					title += '<i class="fa fa-lock" style="font-size: 14px; margin-right: 5px; color: #222;"></i>';
				}
				if (!item.visible) {
					title += '<i class="fa fa-eye-slash" style="font-size: 14px; margin-right: 5px; color: #222;"></i>';
				}

				cmp = container.add({
					xtype: 'sdscCategoryGrid',
					margin: '10 0 0 0',
					title: title + '<span style="margin-left: 5px;">' + item.forumName + ' (' + item.forumCategoryList.length + ')</span>',
					categoryData: item.forumCategoryList,
					collapsed: !item.forumCategoryList.length,
					listeners: {
						itemdblclick: 'onItemDoubleClick'
					}
				});
				if (forumId === item.forumId) {
					c.getView().on({
						afterlayout: function () {
							this.getEl().scrollIntoView(c.getView().getEl(), false, true).focus();
							//TODO PDA: finish scrolling (on "sdscTopicGrid")
						},
						scope: cmp,
						single: true
					});
				}

				if (item.forumActivityTogglingPermissionLevel === enabledPlName) {
					lockMenu.push({
						iconCls: 'fa fa-size-24px ' + (item.active ? 'fa-unlock' : 'fa-lock'),
						text: '<b>' + item.forumName + '</b> ' + (item.active ? SDSC.i18n.text.KEY5 : SDSC.i18n.text.KEY22),
						handler: c.onForumActivityToggle.bind(c, item.forumId, item.changeTimestamp)
					});
				}

				if (item.forumVisibilityTogglingPermissionLevel === enabledPlName) {
					visibilityMenu.push({
						iconCls: 'fa fa-size-24px ' + (item.visible ? 'fa-eye' : 'fa-eye-slash'),
						text: '<b>' + item.forumName + '</b> ' + (item.visible ? SDSC.i18n.text.KEY13 : SDSC.i18n.text.KEY2),
						handler: c.onForumVisibilityToggle.bind(c, item.forumId, item.changeTimestamp)
					});
				}

				if (item.forumDeletionPermissionLevel === enabledPlName) {
					deleteMenu.push({
						iconCls: 'fa fa-trash fa-size-24px',
						text: '<b>' + item.forumName + '</b> ' + SDSC.i18n.text.KEY29,
						handler: c.onForumDelete.bind(c, item.forumId, item.changeTimestamp)
					});
				}
			}

			this.lookupReference('lockButton').setHidden(!lockMenu.length).setMenu(lockMenu);
			this.lookupReference('visibilityButton').setHidden(!visibilityMenu.length).setMenu(visibilityMenu);
			this.lookupReference('deleteButton').setHidden(!deleteMenu.length).setMenu(deleteMenu);

		}, this);
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'forumDialog',
			title: SDSC.i18n.text.KEY18,
			modal: true,
			resetOnShow: true,
			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonSave({
						handler: 'onCreateForum',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: 'onCreateForumCancel'
					})
				],
				items: [
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY21,
						labelWidth: 120,
						allowBlank: false,
						bind: {
							value: '{newForumName}'
						}
					}
				]
			}
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'categoryDialog',
			title: SDSC.i18n.text.KEY23,
			modal: true,
			resetOnShow: true,
			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonSave({
						handler: 'onCreateCategory',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: 'onCreateCategoryCancel'
					})
				],
				fieldDefaults: {
					labelWidth: 130
				},
				items: [
					{
						xtype: 'bcComboBox',
						fieldLabel: SDSC.i18n.text.KEY20,
						allowBlank: false,
						editable: false,
						queryMode: 'local',
						valueField: SDSC.modelGen.community.forum.ForumInfoOTOModel.metadata.forumId.name,
						displayField: SDSC.modelGen.community.forum.ForumInfoOTOModel.metadata.forumName.name,
						bind: {
							store: '{forumItemStore}',
							value: '{newCategoryForumId}'
						}
					},
					{
						xtype: 'bcTextField',
						fieldLabel: SDSC.i18n.text.KEY9,
						allowBlank: false,
						bind: {
							value: '{newCategoryName}'
						}
					}
				]
			}
		},
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'forumOrderingDialog',
			width: 500,
			maxHeight: 600,
			title: SDSC.i18n.text.KEY49 + ' - ' + SDSC.i18n.text.KEY67,
			modal: true,
			resetOnShow: true,
			scrollable: true,
			layout: 'fit',
			buttons: [
				'->',
				BC.component.Button.createButtonSave({
					handler: 'onForumItemsOrder',
					formBind: true
				}),
				BC.component.Button.createButtonCancel({
					handler: 'onForumItemsOrderCancel'
				})
			],
			items: [
				{
					xtype: 'bcGridPanel',
					hideHeaders: true,
					viewConfig: {
						plugins: {
							ptype: 'gridviewdragdrop',
							dragText: ''
						}
					},
					bind: {
						store: '{forumItemStore}'
					},
					columns: function () {
						return [
							BC.utils.ClassicGridUtils.getColumnByType({
								metadata: SDSC.modelGen.community.forum.ForumItemOTOModel.metadata.forumName,
								flex: 1
							})
						];
					}
				}
			]
		}
	],

	items: [
		{
			xtype: 'sdscWidget',
			title: SDSC.i18n.text.KEY7,
			margin: '10 10 10 10',
			listeners: {
				refresh: 'onRefresh'
			},
			items: [
				{
					xtype: 'container',
					margin: '10 10 10 10',
					layout: {
						type: 'hbox',
						align: 'center'
					},
					items: [
						{
							xtype: 'sdscForumBreadcrumbs'
						},
						{
							xtype: 'box',
							flex: 1
						},
						{
							xtype: 'sdscSearchContainer',
							checkboxesFirst: true,
							width: 450,
							margin: '0 9 0 0',
							layout: {
								type: 'hbox'
							},
							bind: {
								searchParams: '{searchParams}'
							}
						},
						{
							xtype: 'button',
							margin: '0 9 0 0',
							tooltip: SDSC.i18n.text.KEY49,
							iconCls: 'fa fa-sort-amount-desc',
							handler: 'onForumItemsOrderButtonClick',
							disabled: true,
							hidden: true,
							bind: {
								hidden: '{!forumOrderingButtonBehavior.visible}',
								disabled: '{forumOrderingButtonBehavior.disabled}'
							}
						},
						BC.component.Button.createButtonNew({
							text: '',
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{createButtonBehavior.disabled}',
								visible: '{createButtonBehavior.visible}'
							},
							menu: [
								{
									text: SDSC.i18n.text.KEY18,
									iconCls: 'fa fa-plus fa-size-24px',
									handler: 'onCreateForumButtonClick'
								}, {
									text: SDSC.i18n.text.KEY23,
									iconCls: 'fa fa-plus fa-size-24px',
									handler: 'onCreateCategoryButtonClick'
								}
							]
						}),
						{
							xtype: 'button',
							reference: 'lockButton',
							margin: '0 0 0 1',
							iconCls: 'fa fa-unlock-alt',
							hidden: true
						},
						{
							xtype: 'button',
							reference: 'visibilityButton',
							margin: '0 0 0 1',
							iconCls: 'fa fa-eye-slash',
							hidden: true
						},
						{
							xtype: 'button',
							reference: 'deleteButton',
							margin: '0 0 0 1',
							iconCls: 'fa fa-trash',
							hidden: true
							// }, {
							// 	margin: '0 0 0 10',
							// 	xtype: 'bcComboBox'
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			flex: 1,
			scrollable: true,
			margin: '0 10 10 10',
			items: [
				{
					xtype: 'sdscTopicGrid',
					collapsible: true,
					titleCollapse: true,
					border: false, //true,
					header: {
						titlePosition: 2
					},
					listeners: {
						itemdblclick: 'onItemDoubleClick',
						favouriteToggle: 'onToggleTopicFavourite',
						notificationToggle: 'onToggleTopicNotification'
					},
					bind: {
						title: SDSC.i18n.text.KEY34,
						topicData: '{forumData.' + SDSC.modelGen.community.forum.ForumViewOTOModel.metadata.favouriteForumTopicList.name + '}'
					}
				},
				{
					xtype: 'container',
					reference: 'categoryContainer',
					layout: {
						type: 'vbox',
						align: 'stretch'
					}
				}
			]
		}
	]
});
