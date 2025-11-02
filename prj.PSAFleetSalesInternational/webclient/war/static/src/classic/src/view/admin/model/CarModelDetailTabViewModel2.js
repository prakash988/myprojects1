/**
 * TODO - add description
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTabViewModel2', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarModelDetailTabViewModel2',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.admin.CarModelDetailOTOModel',
        'PSAFS.modelGen.admin.CarModelHistoryItemOTOModel'
    ],

    uses: [
        'PSAFS.i18n'
    ],

    stores: {
        carModelHistoryGridStore: {
            type: 'bcGridStore',
            url: 'admin/readCarModelHistoryBrowse.json',
            tContext: '{tContext}',
            model: 'PSAFS.modelGen.admin.CarModelHistoryItemOTOModel',
            proxy: {
                extraParams: {
                    carModelId: '{carModelId}'
                },
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        }
    },

    data: {
        carModelDetail: null,
        tabMode: BC.utils.BehaviorUtils.modes.view,
        carModelId: null,
        marketId: null,
        mandantId: null,
        marketFieldPermissionLevel: null,
        mandantFieldPermissionLevel: null
    },

    formulas: {
        carModelModificationBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelModificationPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelDeletionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelDeletionPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        testModelDefinitionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.affectedCarModelVersionCodesReportGenerationPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelCopyBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelCopyingPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelHistoryBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelHistoryListViewingPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelVersionListBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelVersionListViewingPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        tabTitle: {
            bind: '{tabMode}',
            get: function (mode) {
                return mode === BC.utils.BehaviorUtils.modes.create ? PSAFS.i18n.text.admin.model.detail.title.MODEL + '-' + BC.i18n.text.common.btn.neu.LABEL :
                    PSAFS.i18n.text.admin.model.detail.title.MODEL
            }
        },
        carModelVersionBtnText: {
            bind: '{carModelDetail.carModelDefinitionType}',
            get: function (carModelDefinitionType){
                if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
                    return PSAFS.i18n.text.view.admin.model.CarModelDetailTab2.button.text.BMVSS_VERSIONS;
                }else{
                    return PSAFS.i18n.text.view.admin.model.CarModelDetailTab2.button.text.LCDV_VERSIONS;
                }
            }
        }
    }
});