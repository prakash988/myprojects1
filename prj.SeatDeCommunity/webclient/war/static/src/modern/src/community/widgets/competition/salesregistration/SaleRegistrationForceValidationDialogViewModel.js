/**
 * SaleRegistrationForceValidationDialogViewModel
 *
 * @author ilja.meleskevic
 * @since 03/04/2024
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SaleRegistrationForceValidationDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscSaleRegistrationForceValidationDialogViewModel',

    data: {
        saleRegistrationId: null,
        saleRegistrationForceValidationDataModificationPermissionLevel: null
    }
});