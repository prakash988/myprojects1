/**
 * Request Tab Controller
 *
 * @author bretislav.kindl
 * @since 19.08.2022
 */
Ext.define('PSAFS.view.request.RequestTabController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsRequestTabController',

    requires: [
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'BC.utils.DateUtils',
        'BC.utils.RequestUtils',
        'PSAFS.component.dataViewer.AuthorizationRankingGroupDataViewer',
        'PSAFS.component.dataViewer.FinancialApprovalRequestDataViewer',
        'PSAFS.i18n',
        'PSAFS.view.request.approval.RequestApprovalTab',
        'PSAFS.view.request.chat.ChatTab'
    ],

    onRefresh: function(){
        let vm = this.getViewModel(),
            me = this,
            v = this.getView();

        v.setMasked(true);
        BC.utils.RequestUtils
            .ajax({
                url: 'financialApprovalAuthorizationRequest/readFinancialApprovalAuthorizationRequest.json',
                tContext: vm.get('tContext'),
                params: {
                    financialApprovalAuthorizationId: vm.get('financialApprovalAuthorizationId'),
                }
            })
            .then(function (result) {
                if (result.success) {
                    /**
                     * @type {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTO} data
                     */
                    var data = result.data;
                    vm.set('requestData',data);
                    v.down('bcFormPanel').setValues(data);
                    me.processFinancialApprovalRequestList(data.financialApprovalRequestList);
                    me.processAuthorizationRankingGroupList(data.authorizationRankingGroupList);
                    v.lookupReference('requestDecisionBtnPanel').setHidden(!BC.utils.BehaviorUtils.isEnabled(data.financialApprovalAuthorizationStateModificationPermissionLevel));

                    //labelAlign fix for small screens
                    Ext.on('resize', me.resizeLabelFix, me);
                    me.resizeLabelFix();

                    vm.notify();
                }
            }).always(function () {
            v.setMasked(false);
        }).done();
    },

    /**
     * @private
     */
    smallWindowSize : false,

    resizeLabelFix: function () {
        const component = this,
            body = Ext.getBody(),
            bodyWidth = (body.getWidth() < window.innerWidth ? body.getWidth() : window.innerWidth);

        let newSmallWindowSizeValue;
        if(bodyWidth < 530){
            newSmallWindowSizeValue = true;
        }else{
            newSmallWindowSizeValue = false;
        }

        if(this.smallWindowSize !== newSmallWindowSizeValue){
            this.smallWindowSize = newSmallWindowSizeValue;
            let fields = component.getView().query('field');
            if(newSmallWindowSizeValue){
                fields.forEach((field) => {
                    field.setLabelAlign('top');
                });
            }else{
                fields.forEach((field) => {
                    field.setLabelAlign('left');
                });
            }
        }
    },

    /**
     *
     * @param {PSAFS.finance.approval.request.FinancialApprovalRequestItemOTO[]} requestList
     */
    processFinancialApprovalRequestList: function (requestList){
        const me = this,
            v = me.getView(),
            financialApprovalRequestListPanel = v.lookupReference('financialApprovalRequestListPanel');
        let generatedRequests = [];
        requestList.forEach((item) => {
            let requestData = {
                date:item.createdAt,
                user:item.createdByUserName,
                subject:item.subject,
                group:item.financialApprovalAuthorizationGroups,
                status:item.requestTypeName
            };
            let newRequest = {
                xtype: 'psafsFinancialApprovalRequestDataViewer',
                data: requestData,
                handler: function(){me.openChat(item)}
            };
            generatedRequests.push(newRequest);
        });
        financialApprovalRequestListPanel.removeAll();
        financialApprovalRequestListPanel.add(generatedRequests)
    },

    /**
     *
     * @param {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRankingGroupItemOTO[]} groupList
     */
    processAuthorizationRankingGroupList: function (groupList){
        const me = this,
            v = me.getView(),
            authorizationRankingGroupListPanel = v.lookupReference('authorizationRankingGroupListPanel');
        let generatedGroups = [];
        groupList.forEach((group) => {
            let rank = {
                xtype: 'component',
                style:{
                    color: '#727173'
                },
                html: '<h2>Rank ' + group.ranking + '</h2>'
            };
            generatedGroups.push(rank);
            group.authorizationInfoList.forEach((item)=>{
                let firstLine = [item.authorizationGroupName, item.authorizationLevel.text].filter(Boolean).join(', '),
                    secondLine = [item.authorizationType.text, item.changedByUserName, BC.utils.DateUtils.formatDate(item.changedAt, BC.utils.DateUtils.formats.DATE_ONLY)].filter(Boolean).join(', ');
                let workflowData = {
                    firstLine: firstLine,
                    secondLine: secondLine,
                    authorizationState: item.authorizationState.id
                };
                let newWorkflow = {
                    xtype: 'psafsAuthorizationRankingGroupDataViewer',
                    data: workflowData
                };
                generatedGroups.push(newWorkflow);
            })
        });
        authorizationRankingGroupListPanel.removeAll();
        authorizationRankingGroupListPanel.add(generatedGroups)
    },

    /**
     *
     * @param {PSAFS.finance.approval.request.FinancialApprovalRequestItemOTO} request
     */
    openChat: function (request){
        PSAFS.component.main.MainBodyBar.openView({
            xtype: 'psafsChatTab',
            viewModel: {
                data: {
                    financialApprovalRequestId: request.financialApprovalRequestId
                }
            }
        });
    },

    financialApprovalCarSegmentListRenderer: function (value){
        let output = '';
        if(Array.isArray(value)){
            value.forEach((item)=>{
                output += item.text;
                output += '\n'
            })
        }
        return output;
    },

    disapproveRequest: function (){
        const me = this,
            vm = me.getViewModel();
        let requestItem = PSAFS.component.main.MainBodyBar.openView({
            xtype: 'psafsRequestApprovalTab',
            viewModel: {
                data: {
                    requestData: vm.get('requestData'),
                    rejectFlag: true
                }
            }
        });
        requestItem.on('datachanged', me.onRefresh, me);
    },

    approveRequest: function (){
        const me = this,
            vm = me.getViewModel();
        let requestItem = PSAFS.component.main.MainBodyBar.openView({
            xtype: 'psafsRequestApprovalTab',
            viewModel: {
                data: {
                    requestData: vm.get('requestData'),
                    rejectFlag: false
                }
            }
        });
    },

    onFinancialApprovalCarSegmentListDataUpdate: function (textArea, data){
        let newHeight = data.length * 36 + 40;
        textArea.setHeight(newHeight);
    }
});