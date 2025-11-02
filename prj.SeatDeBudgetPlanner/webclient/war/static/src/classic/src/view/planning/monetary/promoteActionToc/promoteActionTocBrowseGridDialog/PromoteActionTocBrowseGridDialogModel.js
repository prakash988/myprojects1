/**
 * Promote Action Toc Browse Grid Dialog Model
 *
 * @author bretislav.kindl
 * @since 21.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialogModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdbpPromoteActionTocBrowseGridDialogModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.ToMetadata',
        'BC.data.GridStore',
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'BC.utils.RequestUtils',
        'SDBP.EnumMetadata',
        'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel'
    ],

    stores: {
        gridStore: {
            type: 'bcGridStore',
            url: 'textBlock/readPromoteActionAvailableTocTextBlockBrowse.json',
            tContext: '{tContext}',
            model: 'SDBP.modelGen.planning.monetary.action.TocTextBlockItemOTOModel',
            autoLoad: false,
            listeners: {
                responsedata: 'onResponseData',
            },
            proxy: {
                extraParams: '{extraParams}',
                reader: {
                    totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
                    rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
                }
            }
        },
        availableTocCategoryStore: {
            type: 'bcKeyValueStore',
            tContext: '{tContext}',
            url: 'textBlock/getAvailableFilterTocCategoryList.json',
            model: 'BC.model.KeyValueModel',
            addEmptyValue: true
        },
    },

    formulas: {
        extraParams: {
            bind: {
                promoteActionVersionId: '{promoteActionVersionId}',
                transactionId: '{transactionId}',
            },
            get: function (data) {
                const extraParam = {
                    transactionId: data.transactionId,
                    promoteActionVersionId: data.promoteActionVersionId
                };
                return BC.utils.RequestUtils.encodeRequestParams(extraParam);
            }
        },

        transactionSelectionExtraParams: {
            bind: {
                promoteActionVersionId: '{promoteActionVersionId}',
                excludedTocTextBlockIdList: '{excludedTocTextBlockIdList}'
            },
            get: function (data) {
                return {
                    promoteActionVersionId: data.promoteActionVersionId,
                    excludedTocTextBlockIdList: data.excludedTocTextBlockIdList
                };
            }
        },
    },

    data: {
        selectedRecord: null,
        promoteActionVersionId: null,
        transactionId: null,
        excludedTocTextBlockIdList: [],
        gridConfigCode: 'later'
    }
});