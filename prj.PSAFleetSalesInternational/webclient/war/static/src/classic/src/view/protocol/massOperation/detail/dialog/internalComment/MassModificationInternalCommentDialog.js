/**
 * Mass Modification Internal Comment Dialog
 * PSAFSI-3235
 *
 * @author bretislav.kindl
 * @since 17.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialog', {
    extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsMassModificationInternalCommentDialog',

    requires: [
        'BC.component.form.TextArea',
        'BC.utils.BehaviorUtils',
        'Ext.layout.container.VBox',
        'Ext.toolbar.Fill',
        'PSAFS.component.Button',
        'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationInternalCommentDataOTOModel',
        'PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialogController',
        'PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialogModel'
    ],


    viewModel: {
        type: 'psafsMassModificationInternalCommentDialogModel'
    },

    controller: 'psafsMassModificationInternalCommentDialogController',

	title: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.internalCommentDialog.TITLE,

    modeHolder: true,
    bind: {
        mode: '{dialogMode}'
    },
    listeners: {
        render: 'onRefresh'
    },
    resizable: true,

    width: 500,

    form: {
        xtype: 'bcFormPanel',
        bindToRecord: 'internalCommentData',
        margin: 0,
        padding: 0,
        bbar: [
            '->',
            PSAFS.component.Button.createButtonSave({
                handler: 'onInternalCommentSave',
                formBind: true,

            }),
            PSAFS.component.Button.createButtonEdit({
                handler: 'onEdit',
                bind: {
                    permissionLevel: '{internalCommentData.protocolMassModificationInternalCommentModificationPermissionLevel}'
                }
            }),
            PSAFS.component.Button.createButtonCancel({
                handler: 'onCancel'
            }),
            PSAFS.component.Button.createButtonClose({
                handler: 'onClose'
            })
        ],
        layout: {
            type: 'vbox',
            align: 'stretch'
        },
        items: [
            {
                xtype: 'box',
				html: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.internalCommentDialog.INFO,
            },
            {
                xtype: 'bcTextArea',
                metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationInternalCommentDataOTOModel.metadata.internalComment,
                modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
                flex: 1,
                grow: true,
                growMax: 400,
                growMin: 100,
            }
        ]
    }
});