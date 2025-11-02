/**
 * Mass Modification Execute Update Process Dialog Model
 *
 * @author bretislav.kindl
 * @since 19.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialogModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsMassModificationExecuteUpdateProcessDialogModel',

    stores: {},

    data: {
        executeDialogData: null,
        radioExecutionModeValue: null
    }
});