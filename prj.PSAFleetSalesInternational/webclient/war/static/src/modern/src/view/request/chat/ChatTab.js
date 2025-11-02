/**
 * Chat Tab
 *
 * @author bretislav.kindl
 * @since 31.08.2022
 */
Ext.define('PSAFS.view.request.chat.ChatTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsChatTab',

	requires: [
		'BC.field.TextArea',
		'PSAFS.modelGen.finance.approval.request.NewFinancialApprovalRequestMessageITOModel',
		'PSAFS.view.request.chat.ChatDocumentDialog',
		'PSAFS.view.request.chat.ChatTabController',
		'PSAFS.view.request.chat.ChatTabModel'
	],


	viewModel: {
		type: 'psafsChatTabModel'
	},

	controller: 'psafsChatTabController',

	listeners: {
		initialize: 'onRefresh'
	},

	title: 'Question',
	bind: {
		title: '{title}'
	},

	items: [
		{
			xtype: 'psafsChatDocumentDialog',
			reference: 'chatDocumentDialog'
		},
		{
			xtype: 'container',
			reference: 'chatContainer',
			flex: 1,
			layout: {
				type: 'vbox',
			},
			scrollable: 'y',
			items: [
				{
					xtype: 'toolbar',
					docked: 'bottom',
					layout: {
						pack: 'center'
					},
					style: 'backgroundColor: gray',
					reference: 'chatToolbar',
					items: [

						{
							xtype: 'button',
							iconCls: 'fa fa-plus',
							ui: 'action alt round',
							handler: 'onDocumentButton',
						},
						{
							xtype: 'bcTextArea',
							width: '80%',
							bind: {
								value: '{message}'
							},
							metadata: PSAFS.modelGen.finance.approval.request.NewFinancialApprovalRequestMessageITOModel.metadata.message,
							margin: '0 10'
						},
						{
							xtype: 'button',
							iconCls: 'fa fa-share',
							handler: 'onShareButton',
							ui: 'confirm alt round',
							bind: {
								disabled: '{!message}'
							}
						}
					]
				}
			]
		}
	]
});