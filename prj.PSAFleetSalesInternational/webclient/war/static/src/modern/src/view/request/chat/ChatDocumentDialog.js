/**
 * Chat Document Dialog
 *
 * @author bretislav.kindl
 * @since 02.09.2022
 */
Ext.define('PSAFS.view.request.chat.ChatDocumentDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsChatDocumentDialog',

	requires: [
		'BC.field.FileUploadField',
		'BC.utils.ResourceUtils',
		'Ext.layout.VBox',
		'PSAFS.view.request.chat.ChatTabController'
	],

	controller: 'psafsChatTabController',

	closable: true,
	closeAction: 'hide',

	title: 'Attachments',

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 400,
			scrollable: 'y',
			margin: '2 10 0 0',
			style: 'top: 2px',
			reference: 'document_container',
			items: [
				// {
				// 	xtype: 'bcFileUploadField',
				// 	downloadAllowed: true,
				// 	instantUpload: true,
				// 	emptyText: true,
				// 	required: false,
				// 	listeners: {
				// 		download: 'onDocumentClick'
				// 	},
				// 	fileField: {
				// 		emptyText: 'Attach Document',
				// 		listeners: {
				// 			change: 'onFileChange'
				// 		}
				// 	},
				// 	removeButton: {
				// 		listeners: {
				// 			tap: 'onRemoveBtnClick'
				// 		}
				// 	},
				// 	metadata: { dataType: 'BCiKeyValueOTO', name: 'document' },
				// }
			]
		},
	]
});