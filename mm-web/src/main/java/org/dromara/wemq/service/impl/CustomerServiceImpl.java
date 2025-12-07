package org.dromara.wemq.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.dromara.wemq.mapper.CustomerMapper;
import org.dromara.wemq.mapper.MqPageMapper;
import org.dromara.wemq.model.pojo.Customer;
import org.dromara.wemq.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author NicholasLD
 * @createTime 2023/4/17 14:23
 */
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {
    private final CustomerMapper customerMapper;
    private final MqPageMapper mqPageMapper;

    @Override
    public Integer insertClient(Customer customer) {
        return customerMapper.insert(customer);
    }

    @Override
    public Integer deleteClientById(Long id) {
        return customerMapper.deleteById(id);
    }

    @Override
    public Integer updateClient(Customer customer) {
        return customerMapper.updateById(customer);
    }

    @Override
    public List<Customer> getCustomers() {
        LambdaQueryWrapper<Customer> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .orderByAsc(Customer::getSort);
        return customerMapper.selectList(queryWrapper);
    }

    @Override
    public Integer getCustomerCount() {
        return Math.toIntExact(customerMapper.selectCount(null));
    }
}
