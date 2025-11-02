/**
 * Chat Tab Controller
 *
 * @author bretislav.kindl
 * @since 31.08.2022
 */
Ext.define('PSAFS.view.request.chat.ChatTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsChatTabController',

	requires: [
		'BC.field.FileUploadField',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.component.dataViewer.RequestMessageDataViewer'
	],

	onRefresh: function () {
		let vm = this.getViewModel(),
			me = this,
			v = this.getView();

		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalAuthorizationRequest/readFinancialApprovalRequestDetail.json',
				tContext: vm.get('tContext'),
				params: {
					financialApprovalRequestId: vm.get('financialApprovalRequestId'),
				}
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.finance.approval.request.FinancialApprovalRequestDetailOTO} data
					 */
					let data = result.data;
					vm.set('chatData', data);
					if (!BC.utils.BehaviorUtils.isEnabled(data.financialApprovalRequestMessageCreationPermissionLevel)) {
						v.lookupReference('chatToolbar').setHidden(true);
					}
					me.processMessageList(data.financialApprovalRequestMessageList);
					v.lookupReference('chatDocumentDialog').lookupReference('document_container').removeAll();
					v.lookupReference('chatDocumentDialog').lookupReference('document_container').add(me.fileUploadFiled());
					vm.set('message', null);
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.request.FinancialApprovalRequestMessageOTO[]} messageList
	 */
	processMessageList: function (messageList) {
		const me = this,
			v = me.getView(),
			chatContainer = v.lookupReference('chatContainer');
		let generatedMessages = [];
		messageList.forEach((item) => {
			let msgHeaderLine = BC.utils.DateUtils.formatDate(item.createdAt, BC.utils.DateUtils.formats.DATE_ONLY + ' - ' + BC.utils.DateUtils.formats.TIME_WITHOUT_SECONDS)
				+ ', <b>' + item.createdByUserName + '</b>:';
			let documentList = [];
			item.documentList.forEach((document) => {
				let newDocument = BC.utils.LinkUtils.generateLink(document.text, BC.utils.ResourceUtils.downloadFile.bind(null,
					'system/readDocument.downmedia',
					{ docId: document.id },
					true
				));
				documentList.push(newDocument);
			});
			let newMsg = {
				xtype: 'psafsRequestMessageDataViewer',
				data: {
					msgHeaderLine: msgHeaderLine,
					msgText: item.message,
					msgDocuments: documentList
				}
			};
			generatedMessages.push(newMsg);
		});
		chatContainer.remove(chatContainer.query('psafsRequestMessageDataViewer'));
		chatContainer.add(generatedMessages);
	},

	createNewFinancialApprovalRequestMessageITOModel: function () {
		let vm = this.getViewModel(),
			me = this,
			v = this.getView();

		let newMsg = {
				financialApprovalRequestId: vm.get('financialApprovalRequestId'),
				message: vm.get('message')
			},
			documentIdList = [];
		v.lookupReference('chatDocumentDialog').lookupReference('document_container').items.items.forEach((uploadField) => {
			if (uploadField.getValue() && uploadField.getValue().hasOwnProperty('id')) {
				documentIdList.push(uploadField.getValue().id);
			}
		});
		newMsg.documentIdList = documentIdList;
		return newMsg;
	},

	onShareButton: function () {
		const vm = this.getViewModel(),
			me = this,
			v = this.getView();
		let params = me.createNewFinancialApprovalRequestMessageITOModel();
		v.setMasked(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'financialApprovalAuthorizationRequest/createFinancialApprovalRequestMessage.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
			}).always(function () {
			v.setMasked(false);
		}).done();
	},

	onDocumentButton: function () {
		const me = this,
			v = me.getView(),
			dlg = v.lookupReference('chatDocumentDialog');
		dlg.show();
	},

	onDocumentClick: function (value) {
		BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null
		);
	},

	fileUploadFiled: function () {
		let field = {
			xtype: 'bcFileUploadField',
			downloadAllowed: true,
			instantUpload: true,
			emptyText: true,
			required: false,
			listeners: {
				download: 'onDocumentClick'
			},
			fileField: {
				emptyText: 'Attach Document',
				listeners: {
					change: 'onFileChange'
				}
			},
			removeButton: {
				listeners: {
					tap: 'onRemoveBtnClick'
				}
			},
			metadata: { dataType: 'BCiKeyValueOTO'}
		}
		return field;
	},

	onFileChange: function () {
		const me = this,
			v = me.getView(),
			fileUploadFiledFieldset = v.lookupReference('document_container');
		fileUploadFiledFieldset.add(me.fileUploadFiled());
	},

	onRemoveBtnClick: function (cmp) {
		const me = this,
			fileUploadField = cmp.up('bcFileUploadField');
		fileUploadField.destroy();
		return false;
	}

});