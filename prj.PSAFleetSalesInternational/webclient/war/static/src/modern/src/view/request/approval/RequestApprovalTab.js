/**
 * Request Approval Tab
 *
 * @author bretislav.kindl
 * @since 30.08.2022
 */
Ext.define('PSAFS.view.request.approval.RequestApprovalTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsRequestApprovalTab',

	requires: [
		'BC.field.TextArea',
		'Ext.layout.Center',
		'PSAFS.i18n',
		'PSAFS.view.request.approval.RequestApprovalTabController',
		'PSAFS.view.request.approval.RequestApprovalTabModel'
	],

	viewModel: { type: 'psafsRequestApprovalTabModel' },
	controller: /*  */ 'psafsRequestApprovalTabController',

	listeners: {
	activate: 'onTabActivate'
	},

	title: '',
	bind: {
		title: '{title}'
	},

	items: [
		{
			xtype: 'component',
			style: {
				color: '#727173'
			},
			margin: 20,
			bind: {
				//html: '<h2>{commentHeader}</h2>'
				html: '{commentHeader}'
			}
		},
		{
			xtype: 'bcTextArea',
			label: PSAFS.i18n.text.view.request.approval.RequestApprovalTab.field.COMMENT,
			labelAlign: 'top',
			height: 200,
			margin: 20,
			bind: {
				value: '{comment}'
			}
		},
		{
			xtype:'container',
			layout: 'center',
			items:[
				{
					xtype: 'button',
					ui: 'decline alt round',
					text: PSAFS.i18n.text.view.request.approval.RequestApprovalTab.button.DISAPPROVEREQUEST,
					handler: 'disapproveRequest',
					bind: {
						hidden: '{!rejectFlag}'
					}
				},
				{
					xtype: 'button',
					ui: 'confirm alt round',
					text: PSAFS.i18n.text.view.request.approval.RequestApprovalTab.button.APPROVEREQUEST,
					handler: 'approveRequest',
					bind: {
						hidden: '{rejectFlag}'
					}
				}
			]
		}

	]
});