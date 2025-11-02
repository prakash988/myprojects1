/**
 * Mass Modification Execute Update Process Dialog
 *
 * @author bretislav.kindl
 * @since 19.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialog', {
    extend: 'BC.component.FormDialogWindow',
    alias: 'widget.psafsMassModificationExecuteUpdateProcessDialog',

    requires: [
        'BC.ToMetadata',
        'BC.component.form.RadioGroup',
        'Ext.layout.container.VBox',
        'Ext.toolbar.Fill',
        'PSAFS.component.Button',
        'PSAFS.i18n',
        'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationExecutionDataOTOModel',
        'PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialogController',
        'PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialogModel'
    ],


    viewModel: {
        type: 'psafsMassModificationExecuteUpdateProcessDialogModel'
    },

    controller: 'psafsMassModificationExecuteUpdateProcessDialogController',

	title: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialog.TITLE,

    listeners: {
        render: 'onRefresh'
    },
    resizable: true,

    width: 500,

    form: {
        xtype: 'bcFormPanel',
        bindToRecord: 'executeDialogData',
        margin: 0,
        padding: 0,
        bbar: [
            '->',
            PSAFS.component.Button.createButtonOk({
				text: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialog.executionButton.TEXT,
                handler: 'onExecuteUpdate',
                formBind: true,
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
                html: PSAFS.i18n.text.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialog.INFO2,
            },
            {
                xtype: 'bcRadioGroup',
                reference: 'radioExecutionModeGroup',
                metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationExecutionDataOTOModel.metadata.executionMode,
                defaultBindProperty: null,
                dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
                columns: 1,
                flex: 1,
                vertical: true,
                anchor: '100%',
                defaults: {
                    defaultBindProperty: null
                },
                bind: {
                    value: '{radioExecutionModeValue}'
                },
            }
        ]
    }
});